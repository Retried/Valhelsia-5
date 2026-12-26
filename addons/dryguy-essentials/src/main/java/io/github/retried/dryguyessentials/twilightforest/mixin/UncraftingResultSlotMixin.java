package io.github.retried.dryguyessentials.twilightforest.mixin;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import twilightforest.TFConfig;
import twilightforest.inventory.UncraftingContainer;
import twilightforest.inventory.UncraftingMenu;
import twilightforest.inventory.slot.UncraftingResultSlot;

import java.util.ArrayList;
import java.util.List;

@Mixin(UncraftingResultSlot.class)
public abstract class UncraftingResultSlotMixin {
    @Shadow(remap = false)
    @Final
    private CraftingContainer assemblyMatrix;

    @Unique
    private final List<ItemStack> twilightforestfix$replaced = new ArrayList<>();
    @Unique
    private boolean twilightforestfix$sameStack;

    /**
     * Recrafting takes the player's ingredients first and fills the gaps from the uncrafted item. Ingredients of that item
     * whose place was taken simply vanished. They are given back now, except those marked as worn out.
     *
     * <p>Idea from commit b07402395. That commit put them into the grid, over the rest of the player's stack.
     */
    @Redirect(method = "onTake", at = @At(value = "INVOKE",
            target = "Ltwilightforest/inventory/UncraftingContainer;setItem(ILnet/minecraft/world/item/ItemStack;)V"))
    private void twilightforestfix$keepReplaced(UncraftingContainer uncrafting, int slot, ItemStack empty) {
        ItemStack ingredient = uncrafting.getItem(slot);
        if (!ingredient.isEmpty() && !this.assemblyMatrix.getItem(slot).isEmpty() && !UncraftingMenu.isMarked(ingredient)
                && !TFConfig.COMMON_CONFIG.UNCRAFTING_STUFFS.disableUncrafting.get()) {
            this.twilightforestfix$replaced.add(ingredient.copy());
        }
        uncrafting.setItem(slot, empty);
    }

    @Inject(method = "onTake", at = @At("RETURN"))
    private void twilightforestfix$returnReplaced(Player player, ItemStack result, CallbackInfo ci) {
        for (ItemStack ingredient : this.twilightforestfix$replaced) {
            if (!player.getInventory().add(ingredient)) {
                player.drop(ingredient, false);
            }
        }
        this.twilightforestfix$replaced.clear();
    }

    /**
     * When no recipe matches the grid alone, the game returns the very stacks lying in it as "remaining items". Adding such
     * a stack to itself doubled it. Port of commit 744ecc32e, which also dropped real remainders of the same kind.
     */
    @Redirect(method = "onTake", at = @At(value = "INVOKE",
            target = "Lnet/minecraft/world/item/ItemStack;tagMatches(Lnet/minecraft/world/item/ItemStack;Lnet/minecraft/world/item/ItemStack;)Z"))
    private boolean twilightforestfix$rememberSameStack(ItemStack current, ItemStack remaining) {
        this.twilightforestfix$sameStack = current == remaining;
        return ItemStack.tagMatches(current, remaining);
    }

    @Redirect(method = "onTake", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/item/ItemStack;grow(I)V"))
    private void twilightforestfix$noDuplicates(ItemStack remaining, int count) {
        if (!this.twilightforestfix$sameStack) {
            remaining.grow(count);
        }
    }
}
