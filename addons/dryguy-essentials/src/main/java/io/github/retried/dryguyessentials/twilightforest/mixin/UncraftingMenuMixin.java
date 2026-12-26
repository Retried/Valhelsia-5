package io.github.retried.dryguyessentials.twilightforest.mixin;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import twilightforest.inventory.UncraftingMenu;

/** Recrafting could join enchantments that exclude each other. Port of Twilight Forest commit 6b3e5fce8. */
@Mixin(UncraftingMenu.class)
public abstract class UncraftingMenuMixin {
    @Redirect(method = "slotsChanged", at = @At(value = "INVOKE", remap = false, // added by Forge
            target = "Lnet/minecraft/world/item/enchantment/EnchantmentHelper;getTagEnchantmentLevel(Lnet/minecraft/world/item/enchantment/Enchantment;Lnet/minecraft/world/item/ItemStack;)I"))
    private int twilightforestfix$skipIncompatible(Enchantment innate, ItemStack result) {
        for (Enchantment present : EnchantmentHelper.getEnchantments(result).keySet()) {
            // An enchantment is not "compatible" with itself, but a higher level may still replace a lower one.
            if (present != innate && !present.isCompatibleWith(innate)) {
                return Integer.MAX_VALUE;
            }
        }
        return EnchantmentHelper.getTagEnchantmentLevel(innate, result);
    }
}
