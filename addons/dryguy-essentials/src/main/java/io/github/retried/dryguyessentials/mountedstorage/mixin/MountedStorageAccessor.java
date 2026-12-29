package io.github.retried.dryguyessentials.mountedstorage.mixin;

import com.simibubi.create.content.contraptions.MountedStorage;
import net.minecraftforge.items.ItemStackHandler;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(value = MountedStorage.class, remap = false)
public interface MountedStorageAccessor {
    @Accessor("handler")
    void dryguy$setHandler(ItemStackHandler handler);

    @Accessor("valid")
    void dryguy$setValid(boolean valid);
}
