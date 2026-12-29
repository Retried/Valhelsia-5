package io.github.retried.dryguyessentials.harvester;

import com.simibubi.create.content.contraptions.behaviour.MovementContext;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Consumer;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.FarmBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraftforge.registries.ForgeRegistries;

/**
 * Crops that the Mechanical Harvester skipped, uprooted or picked without any fruit. Each one is picked the way a player
 * picks it by hand, and the plant stays. The blocks are found by name, so none of the mods is required.
 */
public final class HarvestedCrops {

    private interface Crop {
        /** @return whether something was picked */
        boolean harvest(ServerLevel level, BlockPos pos, BlockState state, Consumer<ItemStack> drops);
    }

    private static final Map<ResourceLocation, Crop> CROPS = Map.of(
            new ResourceLocation("blue_skies", "brewberry_bush"), HarvestedCrops::brewberry,
            new ResourceLocation("upgrade_aquatic", "mulberry_vine"), HarvestedCrops::mulberry,
            new ResourceLocation("enlightened_end", "azure_berry_vine_2"), HarvestedCrops::azureBerry,
            new ResourceLocation("atmospheric", "tall_aloe_vera"), HarvestedCrops::tallAloe,
            new ResourceLocation("neapolitan", "vanilla_vine"), HarvestedCrops::vanilla,
            new ResourceLocation("neapolitan", "vanilla_vine_plant"), HarvestedCrops::vanilla,
            new ResourceLocation("aether", "berry_bush"), HarvestedCrops::aetherBerry,
            // The Harvester pulled out the bush that has no berries yet.
            new ResourceLocation("aether", "berry_bush_stem"), (level, pos, state, drops) -> false);

    private HarvestedCrops() {
    }

    /** @return whether the block is one of these crops, ripe or not, so Create has nothing more to do with it */
    public static boolean harvest(MovementContext context, BlockPos pos, BlockState state, Consumer<ItemStack> drops) {
        Crop crop = CROPS.get(ForgeRegistries.BLOCKS.getKey(state.getBlock()));
        if (crop == null || !(context.world instanceof ServerLevel level)) {
            return false;
        }
        if (crop.harvest(level, pos, state, drops)) {
            level.playSound(null, pos, SoundEvents.SWEET_BERRY_BUSH_PICK_BERRIES, SoundSource.BLOCKS, 1, 0.8F + level.random.nextFloat() * 0.4F);
        }
        return true;
    }

    private static boolean brewberry(ServerLevel level, BlockPos pos, BlockState state, Consumer<ItemStack> drops) {
        if (!is(state, "mature", "true")) {
            return false;
        }
        RandomSource random = level.random;
        Block soil = level.getBlockState(pos.below()).getBlock();
        int count = 1 + random.nextInt(2) + (soil instanceof FarmBlock || soil == Blocks.PODZOL ? random.nextInt(3) : 0);
        String berry = is(state, "type", "pink") ? "pink_brewberry" : is(state, "type", "black") ? "black_brewberry" : "brewberry";
        drops.accept(item("blue_skies", berry, count));
        level.setBlockAndUpdate(pos, with(with(state, "mature", "false"), "type", "red"));
        return true;
    }

    private static boolean mulberry(ServerLevel level, BlockPos pos, BlockState state, Consumer<ItemStack> drops) {
        if (!is(state, "age", "4")) {
            return false;
        }
        drops.accept(item("upgrade_aquatic", "mulberry", is(state, "double", "true") ? 2 : 1));
        level.setBlockAndUpdate(pos, with(state, "age", "1"));
        return true;
    }

    private static boolean azureBerry(ServerLevel level, BlockPos pos, BlockState state, Consumer<ItemStack> drops) {
        Block.getDrops(state, level, pos, null).forEach(drops);
        level.setBlockAndUpdate(pos, block("enlightened_end", "azure_berry_vine_0").withPropertiesOf(state));
        return true;
    }

    /** The same result as shears used on the lower half: the short plant stays and grows again. */
    private static boolean tallAloe(ServerLevel level, BlockPos pos, BlockState state, Consumer<ItemStack> drops) {
        BlockPos lower = is(state, "half", "upper") ? pos.below() : pos;
        if (!is(state, "age", "8") || !level.getBlockState(lower).is(state.getBlock()) || !level.getBlockState(lower.above()).is(state.getBlock())) {
            return false;
        }
        drops.accept(item("atmospheric", "yellow_blossoms", 3));
        drops.accept(item("atmospheric", "aloe_kernels", 1));
        drops.accept(item("atmospheric", "aloe_leaves", 3 + level.random.nextInt(5)));
        // Without neighbour updates, because half of the plant would break and drop its items too.
        int flags = Block.UPDATE_CLIENTS | Block.UPDATE_KNOWN_SHAPE;
        level.setBlock(lower.above(), Blocks.AIR.defaultBlockState(), flags);
        level.setBlock(lower, with(block("atmospheric", "aloe_vera").defaultBlockState(), "age", "2"), flags);
        return true;
    }

    /** Cuts the vine from here to its tip. The first block of the vine stays, so it can grow again. */
    private static boolean vanilla(ServerLevel level, BlockPos pos, BlockState state, Consumer<ItemStack> drops) {
        Direction facing = Direction.byName(value(state, "facing").orElse(""));
        if (facing == null || !isVanilla(level.getBlockState(pos.relative(facing.getOpposite())), facing)) {
            return false;
        }
        List<BlockPos> cut = new ArrayList<>();
        // Only in this chunk, because the next one can be claimed by someone else.
        for (BlockPos p = pos; (p.getX() >> 4) == (pos.getX() >> 4) && (p.getZ() >> 4) == (pos.getZ() >> 4)
                && isVanilla(level.getBlockState(p), facing); p = p.relative(facing)) {
            cut.add(p);
        }
        for (int i = cut.size() - 1; i >= 0; i--) {
            Block.getDrops(level.getBlockState(cut.get(i)), level, cut.get(i), null).forEach(drops);
            level.setBlockAndUpdate(cut.get(i), Blocks.AIR.defaultBlockState());
        }
        return true;
    }

    private static boolean isVanilla(BlockState state, Direction facing) {
        ResourceLocation name = ForgeRegistries.BLOCKS.getKey(state.getBlock());
        return name.getNamespace().equals("neapolitan") && name.getPath().startsWith("vanilla_vine") && is(state, "facing", facing.getSerializedName());
    }

    private static boolean aetherBerry(ServerLevel level, BlockPos pos, BlockState state, Consumer<ItemStack> drops) {
        Block stem = block("aether", "berry_bush_stem");
        // Without a player the loot table adds the stem, which stays in the ground here.
        Block.getDrops(state, level, pos, null).stream().filter(stack -> !stack.is(stem.asItem())).forEach(drops);
        level.setBlockAndUpdate(pos, stem.withPropertiesOf(state));
        return true;
    }

    private static Block block(String mod, String name) {
        return ForgeRegistries.BLOCKS.getValue(new ResourceLocation(mod, name));
    }

    private static ItemStack item(String mod, String name, int count) {
        return new ItemStack(ForgeRegistries.ITEMS.getValue(new ResourceLocation(mod, name)), count);
    }

    private static Optional<String> value(BlockState state, String property) {
        return Optional.ofNullable(state.getBlock().getStateDefinition().getProperty(property)).map(p -> name(state, p));
    }

    private static <T extends Comparable<T>> String name(BlockState state, Property<T> property) {
        return property.getName(state.getValue(property));
    }

    private static boolean is(BlockState state, String property, String value) {
        return value(state, property).filter(value::equals).isPresent();
    }

    private static BlockState with(BlockState state, String property, String value) {
        Property<?> found = state.getBlock().getStateDefinition().getProperty(property);
        return found == null ? state : with(state, found, value);
    }

    private static <T extends Comparable<T>> BlockState with(BlockState state, Property<T> property, String value) {
        return property.getValue(value).map(v -> state.setValue(property, v)).orElse(state);
    }
}
