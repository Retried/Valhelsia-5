package io.github.retried.dryguyessentials.visionenhancement;

import java.util.Collection;
import mekanism.client.ClientTickHandler;
import net.minecraft.client.Minecraft;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;

/** Leaves the night vision of the Mekanism helmet out of lists of effects that are drawn. The effect itself stays. */
public final class HelmetNightVision {

    /** The helmet renews its effect to this many ticks on every tick. */
    private static final int HELMET_DURATION = 220;

    private HelmetNightVision() {
    }

    public static Collection<MobEffectInstance> hide(Collection<MobEffectInstance> effects) {
        for (MobEffectInstance effect : effects) {
            if (isFromHelmet(effect)) {
                return effects.stream().filter(other -> other != effect).toList();
            }
        }
        return effects;
    }

    /**
     * The flags alone are not enough: the helmet also puts them on a longer night vision from a potion,
     * which has to stay visible, but it does not change its duration.
     */
    private static boolean isFromHelmet(MobEffectInstance effect) {
        return effect.getEffect() == MobEffects.NIGHT_VISION && effect.getDuration() <= HELMET_DURATION
                && !effect.isVisible() && !effect.showIcon()
                && ClientTickHandler.isVisionEnhancementOn(Minecraft.getInstance().player);
    }
}
