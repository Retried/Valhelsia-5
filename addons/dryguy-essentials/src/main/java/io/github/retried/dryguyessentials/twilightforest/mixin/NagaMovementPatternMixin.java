package io.github.retried.dryguyessentials.twilightforest.mixin;

import io.github.retried.dryguyessentials.twilightforest.BreakableDaze;
import io.github.retried.dryguyessentials.twilightforest.StunlessNaga;
import net.minecraft.core.BlockPos;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import twilightforest.entity.ai.goal.NagaMovementPattern;
import twilightforest.entity.boss.Naga;

/**
 * The Naga fight from Twilight Forest for 1.20.1, commit 2fd41acab. Speeds stay as in 1.19.2.
 * A charge that breaks shields is a normal CHARGE state with a flag on the Naga.
 */
@Mixin(NagaMovementPattern.class)
public abstract class NagaMovementPatternMixin implements BreakableDaze {
    @Shadow(remap = false)
    @Final
    private Naga naga;
    @Shadow(remap = false)
    private NagaMovementPattern.MovementState state;
    @Shadow(remap = false)
    private int stateCounter;
    @Shadow(remap = false)
    private boolean clockwise;

    @Unique
    private boolean twilightforestfix$chargeChosen;

    @Shadow(remap = false)
    private void transitionState() {
        throw new AssertionError();
    }

    @Shadow(remap = false)
    private void crumbleBelowTarget(int range) {
        throw new AssertionError();
    }

    @Shadow(remap = false)
    private BlockPos findCirclePoint(boolean clockwise, double radius, double rotation) {
        throw new AssertionError();
    }

    @Shadow(remap = false)
    public abstract void doCircle();

    @Inject(method = "tick", at = @At("HEAD"), cancellable = true)
    private void twilightforestfix$newFight(CallbackInfo ci) {
        ci.cancel();
        if (!this.naga.getNavigation().isDone()) {
            // Give up when stuck. This happens mostly when mob griefing is off.
            if (this.naga.getNavigation().isStuck()) {
                this.naga.getNavigation().stop();
            }
            return;
        }
        LivingEntity target = this.naga.getTarget();
        if (target == null) {
            return;
        }
        if (this.stateCounter-- <= 0) {
            this.transitionState();
            return;
        }
        switch (this.state) {
            case INTIMIDATE -> {
                this.naga.getNavigation().stop();
                this.naga.getLookControl().setLookAt(target, 30.0F, 30.0F);
                this.naga.lookAt(target, 30.0F, 30.0F);
                this.naga.zza = 0.1F;
                this.twilightforestfix$chooseCharge();
            }
            case CRUMBLE -> {
                this.naga.getNavigation().stop();
                this.crumbleBelowTarget(2);
                this.crumbleBelowTarget(3);
            }
            case CHARGE -> {
                this.twilightforestfix$moveTo(this.findCirclePoint(this.clockwise, 5.0D, Math.PI));
                this.naga.setCharging(true);
            }
            case CIRCLE -> {
                this.naga.setCharging(false);
                this.naga.setDazed(false);
                double radius = this.stateCounter % 2 == 0 ? 12.0D : 14.0D;
                if (this.stateCounter == 2) {
                    radius = 16.0D; // hook out slightly before circling
                }
                double rotation = this.stateCounter == 1 ? 0.1D : 1.0D; // almost straight at the player at the end
                this.twilightforestfix$moveTo(this.findCirclePoint(this.clockwise, radius, rotation));
            }
            case DAZE -> {
                this.naga.getNavigation().stop();
                this.naga.setDazed(true);
                this.naga.setCharging(false);
            }
        }
    }

    /** The less health the Naga has and the higher the difficulty, the more often it breaks through shields. */
    @Unique
    private void twilightforestfix$chooseCharge() {
        if (this.twilightforestfix$chargeChosen) {
            return;
        }
        this.twilightforestfix$chargeChosen = true;
        float missingHealth = 1.0F - this.naga.getHealth() / this.naga.getMaxHealth() - 0.25F;
        float chance = Mth.clamp(missingHealth + this.naga.getLevel().getDifficulty().getId() * 0.05F, 0.0F, 0.5F);
        ((StunlessNaga) this.naga).twilightforestfix$setStunless(this.naga.getRandom().nextFloat() * 0.75F < chance);
    }

    @Unique
    private void twilightforestfix$moveTo(BlockPos pos) {
        this.naga.getNavigation().moveTo(pos.getX(), pos.getY(), pos.getZ(), 1.0D);
    }

    /** One charge instead of a second pass right after the first. */
    @Inject(method = "doCharge", at = @At("TAIL"), remap = false)
    private void twilightforestfix$chargeOnce(CallbackInfo ci) {
        this.stateCounter = 2;
    }

    @Inject(method = "doCircle", at = @At("TAIL"), remap = false)
    private void twilightforestfix$endCharge(CallbackInfo ci) {
        this.twilightforestfix$chargeChosen = false;
        ((StunlessNaga) this.naga).twilightforestfix$setStunless(false);
    }

    @Override
    public void twilightforestfix$forceCircle() {
        this.stateCounter = 0;
        this.doCircle();
        this.naga.setDazed(false);
        this.naga.setCharging(false);
    }
}
