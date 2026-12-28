package io.github.retried.dryguyessentials.pneumaticcraft.mixin;

import me.desht.pneumaticcraft.common.block.AbstractPNCBlockWithBoundingBlocks;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.PushReaction;
import org.spongepowered.asm.mixin.Mixin;

/** The Solar Compressor takes up several blocks. Quark's pistons and similar movers tore it apart, which duplicated it. */
@Mixin(AbstractPNCBlockWithBoundingBlocks.class)
public abstract class BoundingBlocksMixin extends Block {
    private BoundingBlocksMixin(Properties properties) {
        super(properties);
    }

    @Override
    public PushReaction getPistonPushReaction(BlockState state) {
        return PushReaction.BLOCK;
    }
}
