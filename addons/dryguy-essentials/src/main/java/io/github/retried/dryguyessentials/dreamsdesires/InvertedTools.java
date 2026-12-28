package io.github.retried.dryguyessentials.dreamsdesires;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.player.PlayerEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.loading.FMLEnvironment;
import uwu.lopyluna.create_dd.content.items.equipment.InvertFunctionPacket;
import uwu.lopyluna.create_dd.infrastructure.config.DesiresConfigs;
import uwu.lopyluna.create_dd.registry.DesiresPackets;

/**
 * The client options that swap when the Excavation Drill and the Deforester Saw work, known to the server.
 * Every client sends its own options, and the server keeps them for each player.
 */
public final class InvertedTools {
    /** The options of one player. */
    public record Options(boolean drill, boolean saw) {
        private static final Options NONE = new Options(false, false);
    }

    private static final Map<UUID, Options> BY_PLAYER = new ConcurrentHashMap<>();

    private InvertedTools() {
    }

    public static void register() {
        MinecraftForge.EVENT_BUS.register(ServerEvents.class);
        if (FMLEnvironment.dist == Dist.CLIENT) {
            MinecraftForge.EVENT_BUS.register(ClientEvents.class);
        }
    }

    public static void set(Player player, Options options) {
        BY_PLAYER.put(player.getUUID(), options);
    }

    public static Options of(Player player) {
        return BY_PLAYER.getOrDefault(player.getUUID(), Options.NONE);
    }

    /** The options in the config of this client. */
    public static Options ofThisClient() {
        var config = DesiresConfigs.client();
        return new Options(config.invertExcavationDrillFunction.get(), config.invertDeforesterSawFunction.get());
    }

    public static final class ServerEvents {
        @SubscribeEvent
        public static void onLogout(PlayerEvent.PlayerLoggedOutEvent event) {
            BY_PLAYER.remove(event.getEntity().getUUID());
        }
    }

    /** Sends the options after joining a world and every time they change. */
    public static final class ClientEvents {
        private static Options sent;

        @SubscribeEvent
        public static void onClientTick(TickEvent.ClientTickEvent event) {
            if (event.phase != TickEvent.Phase.END) {
                return;
            }
            if (Minecraft.getInstance().getConnection() == null || Minecraft.getInstance().player == null) {
                sent = null;
                return;
            }
            Options options = ofThisClient();
            if (!options.equals(sent)) {
                sent = options;
                DesiresPackets.sendToServer(new InvertFunctionPacket());
            }
        }
    }
}
