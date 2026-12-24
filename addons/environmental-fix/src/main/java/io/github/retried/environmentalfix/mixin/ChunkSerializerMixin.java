package io.github.retried.environmentalfix.mixin;

import io.github.retried.environmentalfix.OldPlants;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.chunk.storage.ChunkSerializer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ChunkSerializer.class)
public abstract class ChunkSerializerMixin {

    @ModifyVariable(method = "read", at = @At("HEAD"), argsOnly = true)
    private static CompoundTag environmentalfix$convertOldPlants(CompoundTag chunk) {
        OldPlants.convertChunk(chunk);
        return chunk;
    }
}
