package io.github.retried.dryguyessentials.pneumaticcraft.mixin;

import me.desht.pneumaticcraft.common.block.entity.AbstractPneumaticCraftBlockEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.fluids.FluidUtil;
import net.minecraftforge.fluids.capability.IFluidHandler;
import net.minecraftforge.fluids.capability.IFluidHandler.FluidAction;
import net.minecraftforge.fluids.capability.IFluidHandlerItem;
import net.minecraftforge.items.IItemHandler;
import net.minecraftforge.items.ItemHandlerHelper;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Tanks and other machines emptied a bucket before they checked that the empty bucket fits in the output slot. When it
 * did not fit, the bucket stayed full and was emptied again and again. Now they wait until there is room.
 */
@Mixin(value = AbstractPneumaticCraftBlockEntity.class, remap = false)
public abstract class FluidItemMixin {
    @Inject(method = "processFluidItem", at = @At("HEAD"), cancellable = true)
    private void pneumaticcraftfix$waitForRoom(int inputSlot, int outputSlot, CallbackInfo ci) {
        BlockEntity machine = (BlockEntity) (Object) this;
        IItemHandler items = machine.getCapability(ForgeCapabilities.ITEM_HANDLER).orElse(null);
        IFluidHandler tank = machine.getCapability(ForgeCapabilities.FLUID_HANDLER).orElse(null);
        if (items == null || tank == null) {
            return;
        }
        ItemStack input = items.getStackInSlot(inputSlot);
        ItemStack output = items.getStackInSlot(outputSlot);
        // An empty output slot has room for any container.
        if (input.getCount() != 1 || output.isEmpty()
                || !ItemHandlerHelper.canItemStacksStack(input.getCraftingRemainingItem(), output)) {
            return;
        }
        // Emptying works on a copy, because it changes the item.
        IFluidHandlerItem container = FluidUtil.getFluidHandler(input.copy()).orElse(null);
        if (container == null) {
            return;
        }
        FluidStack fluid = container.drain(1000, FluidAction.SIMULATE);
        if (fluid.isEmpty() || tank.fill(fluid, FluidAction.SIMULATE) != fluid.getAmount()) {
            return;
        }
        container.drain(fluid, FluidAction.EXECUTE);
        if (!items.insertItem(outputSlot, container.getContainer(), true).isEmpty()) {
            ci.cancel();
        }
    }
}
