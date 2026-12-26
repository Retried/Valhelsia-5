package io.github.retried.dryguyessentials.oldworld.mixin;

import com.mojang.datafixers.util.Pair;
import com.teamabnormals.blueprint.common.world.modification.ModdedBiomeSlice;
import com.teamabnormals.blueprint.common.world.modification.ModdedBiomeSlicesManager;
import com.teamabnormals.blueprint.core.util.modification.selection.ConditionedResourceSelector;
import io.github.retried.dryguyessentials.oldworld.BiomeLayout;
import java.util.List;
import net.minecraft.server.MinecraftServer;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(value = ModdedBiomeSlicesManager.class, remap = false)
public abstract class ModdedBiomeSlicesManagerMixin {

    @Shadow
    private static ModdedBiomeSlicesManager INSTANCE;

    @Shadow
    @Final
    private List<Pair<ConditionedResourceSelector, ModdedBiomeSlice>> unassignedSlices;

    @Inject(method = "onServerAboutToStart", at = @At("HEAD"))
    private static void oldworldfix$restoreOldLayout(MinecraftServer server, CallbackInfo ci) {
        if (INSTANCE != null) {
            BiomeLayout.restoreSlices(server, ((ModdedBiomeSlicesManagerMixin) (Object) INSTANCE).unassignedSlices);
        }
    }
}
