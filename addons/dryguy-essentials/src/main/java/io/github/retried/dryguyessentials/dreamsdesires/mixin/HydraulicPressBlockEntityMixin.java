package io.github.retried.dryguyessentials.dreamsdesires.mixin;

import com.simibubi.create.foundation.blockEntity.behaviour.fluid.SmartFluidTankBehaviour;
import net.minecraft.core.Direction;
import net.minecraftforge.common.capabilities.Capability;
import net.minecraftforge.common.capabilities.ForgeCapabilities;
import net.minecraftforge.common.util.LazyOptional;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import uwu.lopyluna.create_dd.content.blocks.kinetics.hydraulic_press.HydraulicPressBlockEntity;

/** Mods may ask a block for its tank without naming a side, and the Hydraulic Press crashed the game then. */
@Mixin(value = HydraulicPressBlockEntity.class, remap = false)
public abstract class HydraulicPressBlockEntityMixin {
    @Shadow
    SmartFluidTankBehaviour tank;

    @Inject(method = "getCapability", at = @At("HEAD"), cancellable = true)
    private <T> void dryguy$allowNoSide(Capability<T> capability, Direction side, CallbackInfoReturnable<LazyOptional<T>> cir) {
        if (side == null && capability == ForgeCapabilities.FLUID_HANDLER) {
            cir.setReturnValue(tank.getCapability().cast());
        }
    }
}
