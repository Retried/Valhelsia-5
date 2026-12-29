package io.github.retried.dryguyessentials.malumparticles.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Pseudo;

/** Has no code. It only names the classes that FixMixinPlugin passes to ParticleTypes. */
@Pseudo
@Mixin(targets = {
        "com.sammy.malum.client.ScreenParticleEffects",
        "com.sammy.malum.common.item.curiosities.nitrate.EthericNitrateItem",
        "com.sammy.malum.common.item.curiosities.nitrate.VividNitrateItem",
        "com.sammy.malum.common.item.ether.EtherBrazierItem",
        "com.sammy.malum.common.item.ether.EtherItem",
        "com.sammy.malum.common.item.ether.EtherSconceItem",
        "com.sammy.malum.common.item.ether.EtherTorchItem",
        "com.sammy.malum.common.item.spirit.SpiritShardItem",
        "com.sammy.malum.core.handlers.SoulWardHandler$ClientOnly"
}, remap = false)
public abstract class MalumParticlesMixin {
}
