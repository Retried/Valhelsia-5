package io.github.retried.dryguyessentials.dreamsdesires.mixin;

import com.simibubi.create.foundation.config.ConfigBase;
import io.github.retried.dryguyessentials.dreamsdesires.InvertedTools;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.network.simple.SimpleChannel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import uwu.lopyluna.create_dd.content.items.equipment.excavation_drill.ExcavationDrillItem;

/**
 * Whenever a player broke any block, the server tried to send a packet to itself and to read the client config.
 * On a dedicated server that threw an error, so nobody could break anything.
 */
@Mixin(value = ExcavationDrillItem.class, remap = false)
public abstract class ExcavationDrillItemMixin {
    @Redirect(method = {"onBlockDestroyed", "destroyVein"}, at = @At(value = "INVOKE",
            target = "Lnet/minecraftforge/network/simple/SimpleChannel;sendToServer(Ljava/lang/Object;)V"))
    private static void dryguy$sendNothing(SimpleChannel channel, Object message) {
    }

    @Redirect(method = "onBlockDestroyed", at = @At(value = "INVOKE",
            target = "Lcom/simibubi/create/foundation/config/ConfigBase$ConfigBool;get()Ljava/lang/Object;"))
    private static Object dryguy$optionOfPlayer(ConfigBase.ConfigBool config, BlockEvent.BreakEvent event) {
        return InvertedTools.of(event.getPlayer()).drill();
    }

    @Redirect(method = "destroyVein", at = @At(value = "INVOKE",
            target = "Lcom/simibubi/create/foundation/config/ConfigBase$ConfigBool;get()Ljava/lang/Object;"))
    private static Object dryguy$veinOptionOfPlayer(ConfigBase.ConfigBool config, Level level, BlockState state, BlockPos pos,
                                                    Player player) {
        return InvertedTools.of(player).drill();
    }
}
