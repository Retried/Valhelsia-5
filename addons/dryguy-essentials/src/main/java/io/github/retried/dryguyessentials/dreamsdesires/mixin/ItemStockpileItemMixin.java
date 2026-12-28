package io.github.retried.dryguyessentials.dreamsdesires.mixin;

import net.minecraft.core.BlockPos;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import uwu.lopyluna.create_dd.content.blocks.logistics.item_stockpile.ItemStockpileItem;

/**
 * Adding a layer to a stockpile checked the space and counted the needed blocks in a vertical plane, as if the stockpile
 * was lying down, and then placed them in a horizontal one.
 */
@Mixin(value = ItemStockpileItem.class, remap = false)
public abstract class ItemStockpileItemMixin {
    @Redirect(method = "tryMultiPlace", at = @At(value = "INVOKE", ordinal = 1, remap = true,
            target = "Lnet/minecraft/core/BlockPos;offset(III)Lnet/minecraft/core/BlockPos;"))
    private BlockPos dryguy$checkPlacedLayer(BlockPos start, int x, int z, int none) {
        return start.offset(x, 0, z);
    }
}
