package io.github.retried.dryguyessentials.trackwork;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import net.minecraft.server.packs.FilePackResources;
import net.minecraft.server.packs.PackType;
import net.minecraft.server.packs.repository.Pack;
import net.minecraft.server.packs.repository.PackSource;
import net.minecraftforge.event.AddPackFindersEvent;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.fml.loading.FMLPaths;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/**
 * Takes the models, textures and sounds of Trackwork from the original jar for 1.20.1. They are not under a free
 * license, so the backport in the pack holds only the code, and players get the rest from the page of the author.
 */
public final class TrackworkAssets {
    private static final Logger LOGGER = LoggerFactory.getLogger("Dryguy Essentials");
    private static final String FILE = "trackwork/trackwork-assets.jar";

    private TrackworkAssets() {}

    public static void register() {
        FMLJavaModLoadingContext.get().getModEventBus().addListener(TrackworkAssets::addPack);
    }

    private static void addPack(AddPackFindersEvent event) {
        if (event.getPackType() != PackType.CLIENT_RESOURCES) {
            return;
        }
        Path file = FMLPaths.GAMEDIR.get().resolve(FILE);
        if (!Files.isRegularFile(file)) {
            LOGGER.error("Missing {}. Trackwork blocks will have no textures and no sounds.", file);
            return;
        }
        // At the bottom, so that resource packs chosen by the player can change it.
        event.addRepositorySource((packs, constructor) -> {
            Pack pack = Pack.create("dryguy_essentials/trackwork", true, () -> new Assets(file.toFile()),
                    constructor, Pack.Position.BOTTOM, PackSource.BUILT_IN);
            if (pack != null) {
                packs.accept(pack);
            }
        });
    }

    /** The original has no blockstates for the two larger sprockets. They look right with the one of the small sprocket. */
    private static final class Assets extends FilePackResources {
        private static final String BLOCKSTATES = "assets/trackwork/blockstates/";

        Assets(File file) {
            super(file);
        }

        private static String original(String path) {
            return path.equals(BLOCKSTATES + "med_phys_track.json") || path.equals(BLOCKSTATES + "large_phys_track.json")
                    ? BLOCKSTATES + "phys_track.json" : path;
        }

        @Override
        protected InputStream getResource(String path) throws IOException {
            return super.getResource(original(path));
        }

        @Override
        public boolean hasResource(String path) {
            return super.hasResource(original(path));
        }
    }
}
