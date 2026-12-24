package net.minecraft.world.entity.npc;

import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.trading.MerchantOffer;

/** Compile-time placeholder for the game class. It is not packed into the jar. */
public class VillagerTrades {
    public interface ItemListing {
        /** getOffer(Entity, RandomSource) */
        MerchantOffer m_213663_(Entity trader, RandomSource random);
    }
}
