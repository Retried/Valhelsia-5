package io.github.retried.dryguyessentials.unloadedsections.mixin;

import me.jellysquid.mods.sodium.client.render.SodiumWorldRenderer;
import me.jellysquid.mods.sodium.client.render.chunk.RenderSection;
import net.minecraft.world.level.block.entity.BlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/**
 * With asynchronous occlusion culling, Embeddium draws the previous list of visible sections until the new one is ready.
 * After a teleport that list has sections that are already unloaded, and asking them for their chests, signs and
 * machines crashed the game. The callers already skip a section that has none.
 */
@Mixin(value = SodiumWorldRenderer.class, remap = false)
public abstract class SodiumWorldRendererMixin {

    @Redirect(
            method = {"renderBlockEntities*", "blockEntityIterator", "forEachVisibleBlockEntity"},
            at = @At(
                    value = "INVOKE",
                    target = "Lme/jellysquid/mods/sodium/client/render/chunk/RenderSection;getCulledBlockEntities()[Lnet/minecraft/world/level/block/entity/BlockEntity;"
            ),
            require = 3
    )
    private BlockEntity[] dryguy$skipUnloaded(RenderSection section) {
        return section == null ? null : section.getCulledBlockEntities();
    }
}
