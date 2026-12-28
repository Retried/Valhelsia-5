package io.github.retried.dryguyessentials.dreamsdesires.mixin;

import com.simibubi.create.foundation.utility.BlockHelper;
import java.util.function.Consumer;
import net.minecraft.core.BlockPos;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.SmeltingRecipe;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;
import org.spongepowered.asm.mixin.injection.Redirect;
import uwu.lopyluna.create_dd.content.blocks.kinetics.modular_drill.ModularDrillBlockEntity;

@Mixin(ModularDrillBlockEntity.class)
public abstract class ModularDrillBlockEntityMixin {
    @Unique
    private ItemStack dryguy$smelted;

    @Shadow(remap = false)
    private void defaultBlockBreaking(BlockState state) {
        throw new AssertionError();
    }

    @Redirect(method = "performAutoSmelting", remap = false, at = @At(value = "INVOKE", remap = true,
            target = "Lnet/minecraft/world/item/crafting/SmeltingRecipe;getResultItem()Lnet/minecraft/world/item/ItemStack;"))
    private ItemStack dryguy$rememberResult(SmeltingRecipe recipe) {
        dryguy$smelted = recipe.getResultItem();
        return dryguy$smelted;
    }

    /**
     * The smelting head dropped the stack that belongs to the recipe. After somebody picked it up, furnaces made nothing
     * from that ore until the recipes were loaded again. Every drop is a copy now.
     */
    @ModifyArg(method = "performAutoSmelting", remap = false, at = @At(value = "INVOKE",
            target = "Lcom/simibubi/create/foundation/utility/BlockHelper;destroyBlock(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;FLjava/util/function/Consumer;)V"))
    private Consumer<ItemStack> dryguy$dropCopies(Level level, BlockPos pos, float effectChance, Consumer<ItemStack> dropResult) {
        ItemStack result = dryguy$smelted;
        return drop -> {
            if (!drop.isEmpty()) {
                Block.popResource(level, pos, result.copy());
            }
        };
    }

    /**
     * The enchantments of the head were put on the global empty stack, where they stayed and did nothing to the mined block.
     * They need a real tool.
     */
    @Redirect(method = "performEnchantableMining", remap = false, at = @At(value = "FIELD", remap = true, opcode = Opcodes.GETSTATIC,
            target = "Lnet/minecraft/world/item/ItemStack;EMPTY:Lnet/minecraft/world/item/ItemStack;"))
    private ItemStack dryguy$realTool() {
        return new ItemStack(Items.NETHERITE_PICKAXE);
    }

    /** The crusher head destroyed every block that can't be crushed, for example a chest. The last branch now drops the block. */
    @Redirect(method = "performCrushing", remap = false, at = @At(value = "INVOKE", ordinal = 3,
            target = "Lcom/simibubi/create/foundation/utility/BlockHelper;destroyBlock(Lnet/minecraft/world/level/Level;Lnet/minecraft/core/BlockPos;FLjava/util/function/Consumer;)V"))
    private void dryguy$dropUncrushable(Level level, BlockPos pos, float effectChance, Consumer<ItemStack> dropNothing) {
        defaultBlockBreaking(level.getBlockState(pos));
    }
}
