package io.github.retried.dryguyessentials.dreamsdesires.mixin;

import net.minecraft.world.entity.player.Abilities;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import uwu.lopyluna.create_dd.content.packet.JetpackActivatePacket;

/** Players without this jetpack had every other way of flying in survival switched off, in every tick. */
@Mixin(value = JetpackActivatePacket.class, remap = false)
public abstract class JetpackActivatePacketMixin {
    @Redirect(method = "lambda$handle$0", at = @At(value = "FIELD", remap = true, opcode = Opcodes.GETFIELD,
            target = "Lnet/minecraft/world/entity/player/Abilities;flying:Z"))
    private boolean dryguy$keepAllowedFlight(Abilities abilities) {
        return abilities.flying && !abilities.mayfly;
    }
}
