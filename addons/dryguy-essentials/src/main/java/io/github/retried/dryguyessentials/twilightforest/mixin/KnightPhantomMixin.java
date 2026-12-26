package io.github.retried.dryguyessentials.twilightforest.mixin;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.FlyingMob;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import org.jetbrains.annotations.Nullable;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import twilightforest.entity.boss.KnightPhantom;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * One boss bar for the whole group of Knight Phantoms. Port of Twilight Forest commit 84ae5d740.
 * The knight with number 0 leads the group and shows the bar. When it dies, another one takes its number.
 */
@Mixin(KnightPhantom.class)
public abstract class KnightPhantomMixin extends FlyingMob {
    /** Saved in worlds, so it keeps the name from when this was a separate mod. */
    @Unique
    private static final String twilightforestfix$GROUP_SIZE_TAG = "TwilightForestFixGroupSize";

    @Shadow(remap = false)
    private int number;

    @Unique
    private final ServerBossEvent twilightforestfix$bossBar = new ServerBossEvent(this.getDisplayName(), BossEvent.BossBarColor.WHITE, BossEvent.BossBarOverlay.PROGRESS);
    @Unique
    private final Set<ServerPlayer> twilightforestfix$watching = new HashSet<>();
    /** Includes the knights that are already dead, so that the bar does not refill. */
    @Unique
    private int twilightforestfix$groupSize = 1;

    private KnightPhantomMixin(EntityType<? extends FlyingMob> type, Level level) {
        super(type, level);
    }

    @Shadow(remap = false)
    public abstract List<KnightPhantom> getNearbyKnights();

    @Shadow(remap = false)
    public abstract void setNumber(int number);

    @Shadow(remap = false)
    private void updateMyNumber() {
        throw new AssertionError();
    }

    @Override
    public void setCustomName(@Nullable Component name) {
        super.setCustomName(name);
        this.twilightforestfix$bossBar.setName(this.getDisplayName());
    }

    @Override
    public void startSeenByPlayer(ServerPlayer player) {
        super.startSeenByPlayer(player);
        this.twilightforestfix$watching.add(player);
    }

    @Override
    public void stopSeenByPlayer(ServerPlayer player) {
        super.stopSeenByPlayer(player);
        this.twilightforestfix$watching.remove(player);
        this.twilightforestfix$bossBar.removePlayer(player);
    }

    @Inject(method = "aiStep", at = @At("TAIL"))
    private void twilightforestfix$updateBossBar(CallbackInfo ci) {
        if (this.level.isClientSide()) {
            return;
        }
        if (this.number != 0) {
            this.twilightforestfix$bossBar.removeAllPlayers();
            return;
        }
        List<KnightPhantom> knights = this.getNearbyKnights();
        if (!this.isAlive() && !knights.isEmpty()) {
            // The next leader shows the bar now.
            this.twilightforestfix$bossBar.removeAllPlayers();
            return;
        }

        int groupSize = Math.max(this.twilightforestfix$groupSize, knights.size());
        for (KnightPhantom knight : knights) {
            groupSize = Math.max(groupSize, ((KnightPhantomMixin) (Object) knight).twilightforestfix$groupSize);
        }
        float health = 0.0F;
        float maxHealth = Math.max(0, groupSize - knights.size()) * this.getMaxHealth();
        for (KnightPhantom knight : knights) {
            ((KnightPhantomMixin) (Object) knight).twilightforestfix$groupSize = groupSize;
            health += knight.getHealth();
            maxHealth += knight.getMaxHealth();
        }
        this.twilightforestfix$groupSize = groupSize;
        this.twilightforestfix$bossBar.setProgress(maxHealth > 0.0F ? Math.min(1.0F, health / maxHealth) : 0.0F);
        this.twilightforestfix$watching.forEach(this.twilightforestfix$bossBar::addPlayer);
    }

    /** Lets the group choose a new leader at once. Before, that waited for the next change of formation. */
    @Inject(method = "die", at = @At("TAIL"))
    private void twilightforestfix$chooseNewLeader(DamageSource cause, CallbackInfo ci) {
        if (!this.level.isClientSide()) {
            for (KnightPhantom knight : this.getNearbyKnights()) {
                ((KnightPhantomMixin) (Object) knight).updateMyNumber();
            }
        }
    }

    /** The last knight kept its old number, so there was no leader. */
    @Inject(method = "updateMyNumber", at = @At("HEAD"), remap = false)
    private void twilightforestfix$lastKnightLeads(CallbackInfo ci) {
        if (this.number != 0 && this.isAlive() && this.getNearbyKnights().size() == 1) {
            this.setNumber(0);
        }
    }

    /** Looks for the group within 64 blocks instead of 32. */
    @ModifyConstant(method = "getNearbyKnights", constant = @Constant(doubleValue = 32.0D), remap = false)
    private double twilightforestfix$widerGroup(double range) {
        return 64.0D;
    }

    @Inject(method = "addAdditionalSaveData", at = @At("TAIL"))
    private void twilightforestfix$saveGroupSize(CompoundTag tag, CallbackInfo ci) {
        tag.putInt(twilightforestfix$GROUP_SIZE_TAG, this.twilightforestfix$groupSize);
    }

    @Inject(method = "readAdditionalSaveData", at = @At("TAIL"))
    private void twilightforestfix$loadGroupSize(CompoundTag tag, CallbackInfo ci) {
        this.twilightforestfix$groupSize = Math.max(1, tag.getInt(twilightforestfix$GROUP_SIZE_TAG));
        this.twilightforestfix$bossBar.setName(this.getDisplayName());
    }
}
