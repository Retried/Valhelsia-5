package io.github.retried.dryguyessentials.memoryleak;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.PlayerAdvancements;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.LevelAccessor;
import net.minecraftforge.fml.ModList;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * Some mods keep worlds in static collections and never remove them, so every world opened in one game stays in memory.
 * The collections are caches or are filled again when a world loads, so entries of a stopped server can go.
 */
public final class ClosedWorld {
    private static final Logger LOGGER = LogManager.getLogger("Dryguy Essentials/memory leak");

    private record StaticMap(String modId, String className, String field) {
    }

    private static final List<StaticMap> MAPS = List.of(
            new StaticMap("citadel", "com.github.alexthe666.citadel.server.world.CitadelServerData", "dataMap"),
            new StaticMap("alexsmobs", "com.github.alexthe666.alexsmobs.world.AMWorldData", "dataMap"),
            new StaticMap("alexsmobs", "com.github.alexthe666.alexsmobs.event.ServerEvents",
                    "BEACHED_CACHALOT_WHALE_SPAWNER_MAP"),
            new StaticMap("domesticationinnovation", "com.github.alexthe668.domesticationinnovation.server.CommonProxy",
                    "COLLAR_TICK_TRACKER_MAP"),
            new StaticMap("createaddition", "com.mrh0.createaddition.energy.network.EnergyNetworkManager", "instances"),
            new StaticMap("ae2wtlib", "de.mari_023.ae2wtlib.wct.CraftingTerminalHandler", "players"));

    private static final Set<PlayerAdvancements> ADVANCEMENTS = Collections.newSetFromMap(new WeakHashMap<>());

    private ClosedWorld() {
    }

    /** Call only when the server has stopped. */
    public static void forget() {
        for (StaticMap map : MAPS) {
            if (!ModList.get().isLoaded(map.modId())) {
                continue;
            }
            try {
                Field field = Class.forName(map.className()).getDeclaredField(map.field());
                field.setAccessible(true);
                ((Map<?, ?>) field.get(null)).keySet().removeIf(ClosedWorld::isServerSide);
            } catch (ReflectiveOperationException | RuntimeException e) {
                LOGGER.warn("Cannot clean {}.{}", map.className(), map.field(), e);
            }
        }
        if (ModList.get().isLoaded("badpackets")) {
            forgetPacketHandlers();
        }
        if (ModList.get().isLoaded("logprot")) {
            forgetProtectedPlayers();
        }
        // Machines that act as players never leave, so nothing else unregisters their advancement listeners.
        List<PlayerAdvancements> advancements = new ArrayList<>(ADVANCEMENTS);
        ADVANCEMENTS.clear();
        advancements.forEach(PlayerAdvancements::stopListening);
    }

    /** Remembers the advancements of a player, real or not, until the server stops. */
    public static void track(PlayerAdvancements advancements) {
        ADVANCEMENTS.add(advancements);
    }

    /** Bad Packets also waits for machines that act as players to disconnect. */
    private static void forgetPacketHandlers() {
        try {
            Object registry = Class.forName("lol.bai.badpackets.impl.registry.ChannelRegistry").getField("C2S").get(null);
            Field handlers = registry.getClass().getDeclaredField("handlers");
            handlers.setAccessible(true);
            ((Collection<?>) handlers.get(registry)).clear();
        } catch (ReflectiveOperationException | RuntimeException e) {
            LOGGER.warn("Cannot clean the packet handlers of Bad Packets", e);
        }
    }

    /** Login Protection only forgets a player when the protection ends, not when the player leaves earlier. */
    private static void forgetProtectedPlayers() {
        try {
            Class<?> type = Class.forName("com.logprot.players.PlayerManager");
            Field players = type.getDeclaredField("playerDataMap");
            players.setAccessible(true);
            ((Map<?, ?>) players.get(type.getMethod("getInstance").invoke(null))).clear();
        } catch (ReflectiveOperationException | RuntimeException e) {
            LOGGER.warn("Cannot clean the player list of Login Protection", e);
        }
    }

    private static boolean isServerSide(Object key) {
        Object owner = key instanceof Entity entity ? entity.level : key;
        return owner instanceof MinecraftServer || owner instanceof LevelAccessor level && !level.isClientSide();
    }
}
