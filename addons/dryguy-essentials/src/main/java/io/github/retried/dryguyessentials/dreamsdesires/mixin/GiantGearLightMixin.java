package io.github.retried.dryguyessentials.dreamsdesires.mixin;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.block.DirectionalBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import uwu.lopyluna.create_dd.content.blocks.kinetics.giant_gear.GiantGearStructuralBlock;

/**
 * The light engine asks for the shape of the outer gear blocks while a chunk is loading. The shape is read from
 * the middle of the gear, and when that lies in a chunk that is still loading, both threads wait for each other
 * and the server never starts. The gear is never a full block, so light does not need its shape.
 */
@Mixin(GiantGearStructuralBlock.class)
public abstract class GiantGearLightMixin extends DirectionalBlock {
    protected GiantGearLightMixin(Properties properties) {
        super(properties);
    }

    @Override
    public boolean propagatesSkylightDown(BlockState state, BlockGetter level, BlockPos pos) {
        return state.getFluidState().isEmpty();
    }
}
