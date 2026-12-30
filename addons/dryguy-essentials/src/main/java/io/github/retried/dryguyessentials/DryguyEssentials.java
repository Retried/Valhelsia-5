package io.github.retried.dryguyessentials;

import io.github.retried.dryguyessentials.backup.RunningBackups;
import io.github.retried.dryguyessentials.dreamsdesires.InvertedTools;
import io.github.retried.dryguyessentials.dynamicmodels.DynamicModels;
import io.github.retried.dryguyessentials.malumsigns.MalumSigns;
import io.github.retried.dryguyessentials.oldplants.OldPlantNames;
import io.github.retried.dryguyessentials.oldworld.OldWorldFix;
import io.github.retried.dryguyessentials.spawner.SpawnerFix;
import io.github.retried.dryguyessentials.trackwork.TrackworkAssets;
import io.github.retried.dryguyessentials.vividcolors.VividColors;
import java.util.Arrays;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.loading.FMLEnvironment;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

/** Starts the fixes that listen to events. The others consist of mixins only, see FixMixinPlugin. */
@Mod(DryguyEssentials.ID)
public final class DryguyEssentials {
    public static final String ID = "dryguy_essentials";

    private static final Logger LOGGER = LoggerFactory.getLogger("Dryguy Essentials");

    public DryguyEssentials() {
        LOGGER.info("Active fixes: {}", Arrays.stream(Fix.values()).filter(Fix::isActive).toList());
        if (Fix.BACKUP.isActive()) {
            RunningBackups.register();
        }
        if (Fix.DREAMS_DESIRES.isActive()) {
            InvertedTools.register();
        }
        if (Fix.DYNAMIC_MODELS.isActive() && FMLEnvironment.dist == Dist.CLIENT) {
            DynamicModels.register();
        }
        if (Fix.MALUM_SIGNS.isActive() && FMLEnvironment.dist == Dist.CLIENT) {
            MalumSigns.register();
        }
        if (Fix.OLD_PLANTS.isActive()) {
            new OldPlantNames();
        }
        if (Fix.OLD_WORLD.isActive()) {
            new OldWorldFix();
        }
        if (Fix.SPAWNER.isActive()) {
            new SpawnerFix();
        }
        if (Fix.TRACKWORK.isActive() && FMLEnvironment.dist == Dist.CLIENT) {
            TrackworkAssets.register();
        }
        if (Fix.VIVID_COLORS.isActive() && FMLEnvironment.dist == Dist.CLIENT) {
            VividColors.register();
        }
    }
}
