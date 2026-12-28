package io.github.retried.dryguyessentials.pneumaticcraft.mixin;

import me.desht.pneumaticcraft.common.recipes.special.DroneColorCrafting;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Dyeing a stack of drones used up one drone and gave the whole stack back. Now one drone gives one drone. */
@Mixin(DroneColorCrafting.class)
public abstract class DroneColorCraftingMixin {
    @Inject(method = "assemble(Lnet/minecraft/world/inventory/CraftingContainer;)Lnet/minecraft/world/item/ItemStack;", at = @At("RETURN"))
    private void pneumaticcraftfix$dyeOneDrone(CraftingContainer grid, CallbackInfoReturnable<ItemStack> cir) {
        ItemStack drone = cir.getReturnValue();
        if (!drone.isEmpty()) {
            drone.setCount(1);
        }
    }
}
