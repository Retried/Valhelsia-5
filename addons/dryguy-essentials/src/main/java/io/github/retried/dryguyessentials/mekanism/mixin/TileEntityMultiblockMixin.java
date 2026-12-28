package io.github.retried.dryguyessentials.mekanism.mixin;

import java.util.Objects;
import java.util.UUID;
import mekanism.common.tile.prefab.TileEntityMultiblock;
import org.objectweb.asm.Opcodes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

/**
 * Every block of a multiblock remembers which stored contents belong to it. A change of that ID did not mark the chunk
 * as changed, so the old ID could stay on disk and point to old contents after a restart.
 */
@Mixin(value = TileEntityMultiblock.class, remap = false)
public abstract class TileEntityMultiblockMixin {
    @Shadow
    protected UUID cachedID;

    @Redirect(method = "onUpdateServer()V", at = @At(value = "FIELD", opcode = Opcodes.PUTFIELD,
            target = "Lmekanism/common/tile/prefab/TileEntityMultiblock;cachedID:Ljava/util/UUID;"))
    private void mekanismfix$saveNewId(TileEntityMultiblock<?> tile, UUID id) {
        if (!Objects.equals(cachedID, id)) {
            cachedID = id;
            tile.markForSave();
        }
    }
}
