package io.github.retried.dryguyessentials.oldworld.mixin;

import io.github.retried.dryguyessentials.oldworld.OldBlocks;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

/** Create reads the blocks of trains and other contraptions with this method. */
@Mixin(NbtUtils.class)
public abstract class NbtUtilsMixin {

    @ModifyVariable(method = "readBlockState", at = @At("HEAD"), argsOnly = true)
    private static CompoundTag oldworldfix$convertOldState(CompoundTag state) {
        OldBlocks.convertState(state);
        return state;
    }
}
