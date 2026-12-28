package io.github.retried.dryguyessentials.blueprint.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import xfacthd.framedblocks.common.item.FramedBlueprintItem;

/** Two equal camos were merged into a full stack, so placing one block from a blueprint took 64 items instead of 2. */
@Mixin(value = FramedBlueprintItem.class, remap = false)
public class FramedBlueprintItemMixin {
    @Redirect(method = "getCamoStacksMerged", at = @At(value = "INVOKE", target = "Ljava/lang/Math;max(II)I"))
    private static int dryguy$mergeCount(int freeSpace, int count) {
        return Math.min(freeSpace, count);
    }
}
