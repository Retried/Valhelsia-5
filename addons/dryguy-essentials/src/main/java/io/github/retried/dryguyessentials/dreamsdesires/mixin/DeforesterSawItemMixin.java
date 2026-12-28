package io.github.retried.dryguyessentials.dreamsdesires.mixin;

import com.simibubi.create.foundation.config.ConfigBase;
import io.github.retried.dryguyessentials.dreamsdesires.InvertedTools;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.network.simple.SimpleChannel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import uwu.lopyluna.create_dd.content.items.equipment.deforester_saw.DeforesterSawItem;

/** The same error as in {@link ExcavationDrillItemMixin}, when a block is broken with the Deforester Saw. */
@Mixin(value = DeforesterSawItem.class, remap = false)
public abstract class DeforesterSawItemMixin {
    @Redirect(method = "destroyTree", at = @At(value = "INVOKE",
            target = "Lnet/minecraftforge/network/simple/SimpleChannel;sendToServer(Ljava/lang/Object;)V"))
    private static void dryguy$sendNothing(SimpleChannel channel, Object message) {
    }

    @Redirect(method = "destroyTree", at = @At(value = "INVOKE",
            target = "Lcom/simibubi/create/foundation/config/ConfigBase$ConfigBool;get()Ljava/lang/Object;"))
    private static Object dryguy$optionOfPlayer(ConfigBase.ConfigBool config, Level level, BlockState state, BlockPos pos,
                                                Player player) {
        return InvertedTools.of(player).saw();
    }
}
