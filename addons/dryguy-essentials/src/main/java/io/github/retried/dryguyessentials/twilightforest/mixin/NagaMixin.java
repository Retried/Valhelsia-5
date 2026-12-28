package io.github.retried.dryguyessentials.twilightforest.mixin;

import io.github.retried.dryguyessentials.twilightforest.BreakableDaze;
import io.github.retried.dryguyessentials.twilightforest.StunlessNaga;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import twilightforest.entity.ai.goal.NagaMovementPattern;
import twilightforest.entity.boss.Naga;

/** The Naga fight from Twilight Forest for 1.20.1, commit 2fd41acab. */
@Mixin(Naga.class)
public abstract class NagaMixin extends Monster implements StunlessNaga {
    @Unique
    private static final EntityDataAccessor<Boolean> twilightforestfix$STUNLESS = SynchedEntityData.defineId(Naga.class, EntityDataSerializers.BOOLEAN);
    @Unique
    private static final float twilightforestfix$STUN_DAMAGE_LIMIT = 15.0F;

    @Shadow(remap = false)
    private NagaMovementPattern movementAI;

    @Unique
    private float twilightforestfix$damageDuringStun;
    @Unique
    private float twilightforestfix$redOverlay;

    private NagaMixin(EntityType<? extends Monster> type, Level level) {
        super(type, level);
    }

    @Shadow(remap = false)
    public abstract boolean isDazed();

    @Override
    public boolean twilightforestfix$isStunless() {
        return this.entityData.get(twilightforestfix$STUNLESS);
    }

    @Override
    public void twilightforestfix$setStunless(boolean stunless) {
        this.entityData.set(twilightforestfix$STUNLESS, stunless);
    }

    @Override
    public float twilightforestfix$redOverlay() {
        return this.twilightforestfix$redOverlay;
    }

    @Inject(method = "defineSynchedData", at = @At("TAIL"))
    private void twilightforestfix$defineStunless(CallbackInfo ci) {
        this.entityData.define(twilightforestfix$STUNLESS, false);
    }

    @Inject(method = "tick", at = @At("HEAD"))
    private void twilightforestfix$showStunless(CallbackInfo ci) {
        if (!this.level.isClientSide()) {
            return;
        }
        if (this.twilightforestfix$isStunless()) {
            if (this.deathTime <= 0) {
                this.level.addParticle(ParticleTypes.ANGRY_VILLAGER, this.getRandomX(0.85D), this.getY() + 2.25D, this.getRandomZ(0.85D), 0.0D, 0.0D, 0.0D);
            }
            this.twilightforestfix$redOverlay = Math.min(0.65F, this.twilightforestfix$redOverlay + 0.01F);
        } else {
            this.twilightforestfix$redOverlay = Math.max(0.0F, this.twilightforestfix$redOverlay - 0.1F);
        }
    }

    /** More than 15 damage ends the stun. */
    @Inject(method = "customServerAiStep", at = @At("TAIL"))
    private void twilightforestfix$endStunEarly(CallbackInfo ci) {
        if (this.twilightforestfix$damageDuringStun > twilightforestfix$STUN_DAMAGE_LIMIT) {
            ((BreakableDaze) this.movementAI).twilightforestfix$forceCircle();
        }
        if (!this.isDazed()) {
            this.twilightforestfix$damageDuringStun = 0.0F;
        }
    }

    @Inject(method = "hurt", at = @At("RETURN"))
    private void twilightforestfix$countStunDamage(DamageSource source, float amount, CallbackInfoReturnable<Boolean> cir) {
        if (cir.getReturnValueZ() && this.isDazed()) {
            this.twilightforestfix$damageDuringStun += amount;
        }
    }

    /** Ramming a shield hurts the Naga half as much as before. */
    @ModifyConstant(method = "doHurtTarget", constant = @Constant(floatValue = 4.0F))
    private float twilightforestfix$weakerRecoil(float damage) {
        return 2.0F;
    }

    @Inject(method = "doHurtTarget", at = @At("HEAD"), cancellable = true)
    private void twilightforestfix$breakShield(Entity target, CallbackInfoReturnable<Boolean> cir) {
        if (this.movementAI.getState() != NagaMovementPattern.MovementState.CHARGE || !this.twilightforestfix$isStunless()
                || !(target instanceof LivingEntity living) || !living.isBlocking()) {
            return;
        }
        if (target instanceof ServerPlayer player) {
            player.getCooldowns().addCooldown(player.getUseItem().getItem(), 200);
            player.getUseItem().hurtAndBreak(10, player, user -> user.broadcastBreakEvent(player.getUsedItemHand()));
            player.stopUsingItem();
            this.level.broadcastEntityEvent(player, (byte) 30); // shield break sound
        }
        living.hurt(DamageSource.mobAttack(this), 4.0F);
        this.playSound(SoundEvents.FOX_BITE, 2.0F, 0.5F);
        this.movementAI.doCircle();
        cir.setReturnValue(false);
    }
}
