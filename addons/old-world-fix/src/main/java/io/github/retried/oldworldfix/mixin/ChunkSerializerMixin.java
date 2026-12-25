package io.github.retried.oldworldfix.mixin;

import io.github.retried.oldworldfix.OldBlocks;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.chunk.storage.ChunkSerializer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(ChunkSerializer.class)
public abstract class ChunkSerializerMixin {

    @ModifyVariable(method = "read", at = @At("HEAD"), argsOnly = true)
    private static CompoundTag oldworldfix$convertOldBlocks(CompoundTag chunk) {
        OldBlocks.convertChunk(chunk);
        return chunk;
    }
}
