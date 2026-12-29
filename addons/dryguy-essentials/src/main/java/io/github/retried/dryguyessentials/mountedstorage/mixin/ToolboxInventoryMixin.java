package io.github.retried.dryguyessentials.mountedstorage.mixin;

import com.simibubi.create.content.equipment.toolbox.ToolboxBlockEntity;
import com.simibubi.create.content.equipment.toolbox.ToolboxInventory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Create expects a toolbox on a contraption to have either no block or a block in a world. Smarter Contraption Storage
 * loads it with a block that is not in a world yet, so the first change of the items after a restart crashed the server.
 */
@Mixin(value = ToolboxInventory.class, remap = false)
public abstract class ToolboxInventoryMixin {
    @Shadow
    boolean settling;
    @Shadow
    private ToolboxBlockEntity blockEntity;

    @Shadow
    public abstract void settle(int compartment);

    @Inject(method = "onContentsChanged", at = @At("HEAD"), cancellable = true)
    private void dryguy$changeWithoutWorld(int slot, CallbackInfo ci) {
        if (blockEntity != null && blockEntity.getLevel() == null) {
            // The same as Create does for a toolbox without a block.
            if (!settling) {
                settle(slot / ToolboxInventory.STACKS_PER_COMPARTMENT);
            }
            ci.cancel();
        }
    }
}
