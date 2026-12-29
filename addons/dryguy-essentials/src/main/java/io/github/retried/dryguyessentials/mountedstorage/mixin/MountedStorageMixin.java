package io.github.retried.dryguyessentials.mountedstorage.mixin;

import com.simibubi.create.AllTags.AllBlockTags;
import com.simibubi.create.content.contraptions.MountedStorage;
import io.github.retried.dryguyessentials.mountedstorage.CrateStorage;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraftforge.items.ItemStackHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(value = MountedStorage.class, remap = false)
public abstract class MountedStorageMixin {

    /**
     * Create checks its own list of blocks that must not store things for a contraption only for some inventories. The
     * others accepted items in slots that are not for storage, and these items were gone after disassembly.
     */
    @Inject(method = "canUseAsStorage", at = @At("HEAD"), cancellable = true)
    private static void dryguy$respectDenyList(BlockEntity entity, CallbackInfoReturnable<Boolean> cir) {
        if (entity != null && AllBlockTags.CONTRAPTION_INVENTORY_DENY.matches(entity.getBlockState())) {
            cir.setReturnValue(false);
        }
    }

    /**
     * A Quark Crate saves its items in its own format. Create read it as an empty inventory with one slot, so after a
     * restart the contraption did not see the items, and disassembly deleted the first stack.
     */
    @Inject(method = "deserialize", at = @At("HEAD"), cancellable = true)
    private static void dryguy$readCrate(CompoundTag tag, CallbackInfoReturnable<MountedStorage> cir) {
        ItemStackHandler crate = tag == null ? null : CrateStorage.read(tag);
        if (crate != null) {
            MountedStorage storage = new MountedStorage(null);
            ((MountedStorageAccessor) storage).dryguy$setHandler(crate);
            ((MountedStorageAccessor) storage).dryguy$setValid(true);
            cir.setReturnValue(storage);
        }
    }
}
