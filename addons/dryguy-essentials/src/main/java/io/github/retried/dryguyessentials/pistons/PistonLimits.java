package io.github.retried.dryguyessentials.pistons;

import io.github.retried.dryguyessentials.DryguyEssentials;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.block.Block;

/** The blocks that pistons leave in place although Quark lets them push blocks with contents. */
public final class PistonLimits {
    public static final TagKey<Block> NOT_PUSHED =
            TagKey.create(Registry.BLOCK_REGISTRY, new ResourceLocation(DryguyEssentials.ID, "not_pushed_by_pistons"));

    private PistonLimits() {
    }
}
