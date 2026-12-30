package io.github.retried.dryguyessentials.oldstructures;

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Map;
import java.util.stream.Collectors;
import net.minecraft.SharedConstants;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.packs.resources.Resource;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.server.ServerStartedEvent;
import net.minecraftforge.event.server.ServerStoppingEvent;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.fml.loading.FMLPaths;
import org.embeddedt.modernfix.structure.CachingStructureManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Converts the structures that mods made for older versions of the game ahead of time. ModernFix keeps every converted
 * structure on the disk, but it converts one only when the world needs it, and the server stands still meanwhile.
 */
public final class OldStructures {
    private static final Logger LOGGER = LoggerFactory.getLogger("Dryguy Essentials/old structures");

    private volatile Thread worker;

    public OldStructures() {
        MinecraftForge.EVENT_BUS.addListener(this::onServerStarted);
        MinecraftForge.EVENT_BUS.addListener(this::onServerStopping);
    }

    private void onServerStarted(ServerStartedEvent event) {
        MinecraftServer server = event.getServer();
        Thread thread = new Thread(() -> convertAll(server), "Dryguy Essentials old structures");
        thread.setDaemon(true);
        thread.setPriority(Thread.MIN_PRIORITY);
        worker = thread;
        thread.start();
    }

    /** The thread stops after the structure it is working on. An interrupt could close the jar that it reads. */
    private void onServerStopping(ServerStoppingEvent event) {
        worker = null;
    }

    private void convertAll(MinecraftServer server) {
        // In the folder of the converted structures, so deleting that folder starts the work again.
        Path marker = FMLPaths.GAMEDIR.get().resolve("modernfix/structureCacheV1/dryguy_essentials.txt");
        String mods = describeMods();
        try {
            if (Files.exists(marker) && Files.readString(marker).equals(mods)) {
                return;
            }
            long start = System.nanoTime();
            Map<ResourceLocation, Resource> structures = server.getResourceManager()
                    .listResources("structures", file -> file.getPath().endsWith(".nbt"));
            for (Map.Entry<ResourceLocation, Resource> structure : structures.entrySet()) {
                if (worker != Thread.currentThread()) {
                    return;
                }
                convert(server, structure.getKey(), structure.getValue());
            }
            Files.createDirectories(marker.getParent());
            Files.writeString(marker, mods);
            LOGGER.info("Checked {} structures in {} s", structures.size(), (System.nanoTime() - start) / 1_000_000_000L);
        } catch (IOException | RuntimeException e) {
            LOGGER.warn("Could not convert old structures ahead of time", e);
        }
    }

    private static void convert(MinecraftServer server, ResourceLocation file, Resource resource) {
        String path = file.getPath();
        ResourceLocation id = new ResourceLocation(file.getNamespace(),
                path.substring("structures/".length(), path.length() - ".nbt".length()));
        try (InputStream stream = resource.open()) {
            CachingStructureManager.readStructureTag(id, server.getFixerUpper(), stream);
        } catch (IOException | RuntimeException e) {
            LOGGER.debug("Could not read structure {}", id, e);
        }
    }

    /** Structures only change together with the mods, so one pass is enough until this text changes. */
    private static String describeMods() {
        return SharedConstants.getCurrentVersion().getWorldVersion() + "\n" + ModList.get().getMods().stream()
                .map(mod -> mod.getModId() + " " + mod.getVersion())
                .sorted()
                .collect(Collectors.joining("\n"));
    }
}
