package io.github.retried.dryguyessentials.tradelist.mixin;

import io.github.retried.dryguyessentials.tradelist.TradeEntity;
import jeresources.collection.TradeList;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.npc.VillagerTrades;
import net.minecraft.world.item.trading.MerchantOffer;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Just Enough Resources asks every trade for sample offers without a villager. Trades that look at the villager throw,
 * and then the whole profession is missing. A trade without an offer also ends the list, so later trades are lost.
 */
@Mixin(value = TradeList.class, remap = false)
public abstract class TradeListMixin {

    @Shadow
    public abstract void addITradeList(VillagerTrades.ItemListing[] listings);

    /** Adds trades one at a time, so a trade without an offer skips only itself. */
    @Inject(method = "addITradeList", at = @At("HEAD"), cancellable = true, remap = false)
    private void tradelistfix$addSeparately(VillagerTrades.ItemListing[] listings, CallbackInfo ci) {
        if (listings == null) {
            ci.cancel();
        } else if (listings.length > 1) {
            for (VillagerTrades.ItemListing listing : listings) {
                addITradeList(new VillagerTrades.ItemListing[] {listing});
            }
            ci.cancel();
        }
    }

    @Redirect(
            method = "addMerchantRecipe",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/entity/npc/VillagerTrades$ItemListing;getOffer(Lnet/minecraft/world/entity/Entity;Lnet/minecraft/util/RandomSource;)Lnet/minecraft/world/item/trading/MerchantOffer;",
                    remap = true
            ),
            remap = false
    )
    private MerchantOffer tradelistfix$getOffer(VillagerTrades.ItemListing listing, Entity trader, RandomSource random) {
        try {
            return listing.getOffer(trader != null ? trader : TradeEntity.get(), random);
        } catch (RuntimeException e) {
            // Trades that need a server, such as explorer maps, have no sample offer on the client.
            return null;
        }
    }
}
