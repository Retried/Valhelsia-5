package io.github.retried.dryguyessentials.dreamsdesires.mixin;

import com.jozufozu.flywheel.api.InstanceData;
import com.jozufozu.flywheel.api.MaterialManager;
import com.jozufozu.flywheel.core.materials.FlatLit;
import com.jozufozu.flywheel.core.materials.model.ModelData;
import com.simibubi.create.content.kinetics.base.KineticBlockEntityInstance;
import com.simibubi.create.content.kinetics.base.flwdata.RotatingData;
import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Stream;
import net.minecraft.core.Direction;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import uwu.lopyluna.create_dd.content.blocks.kinetics.brass_gearbox.BrassGearboxBlockEntity;
import uwu.lopyluna.create_dd.content.blocks.kinetics.brass_gearbox.BrassGearboxInstance;

/**
 * Every side of the Brass Gearbox has either a shaft or a panel, but its model expected both, so the game crashed as soon as
 * a player saw the block. The panels were also drawn far away from the block, and all the shafts turned around one axis.
 */
@Mixin(value = BrassGearboxInstance.class, remap = false)
public abstract class BrassGearboxInstanceMixin extends KineticBlockEntityInstance<BrassGearboxBlockEntity> {
    @Shadow
    ModelData top_panel;
    @Shadow
    RotatingData top_shaft;
    @Shadow
    ModelData bottom_panel;
    @Shadow
    RotatingData bottom_shaft;
    @Shadow
    ModelData north_panel;
    @Shadow
    RotatingData north_shaft;
    @Shadow
    ModelData east_panel;
    @Shadow
    RotatingData east_shaft;
    @Shadow
    ModelData south_panel;
    @Shadow
    RotatingData south_shaft;
    @Shadow
    ModelData west_panel;
    @Shadow
    RotatingData west_shaft;

    protected BrassGearboxInstanceMixin(MaterialManager materialManager, BrassGearboxBlockEntity blockEntity) {
        super(materialManager, blockEntity);
    }

    @Unique
    private Map<Direction, RotatingData> dryguy$shafts() {
        Map<Direction, RotatingData> shafts = new EnumMap<>(Direction.class);
        shafts.put(Direction.UP, top_shaft);
        shafts.put(Direction.DOWN, bottom_shaft);
        shafts.put(Direction.NORTH, north_shaft);
        shafts.put(Direction.EAST, east_shaft);
        shafts.put(Direction.SOUTH, south_shaft);
        shafts.put(Direction.WEST, west_shaft);
        shafts.values().removeIf(Objects::isNull);
        return shafts;
    }

    @Unique
    private Stream<ModelData> dryguy$panels() {
        return Stream.of(top_panel, bottom_panel, north_panel, east_panel, south_panel, west_panel).filter(Objects::nonNull);
    }

    @Inject(method = "<init>", at = @At("RETURN"))
    private void dryguy$place(MaterialManager materialManager, BrassGearboxBlockEntity blockEntity, CallbackInfo ci) {
        dryguy$panels().forEach(panel -> panel.loadIdentity().translate(getInstancePosition()));
        dryguy$rotateShafts();
    }

    @Unique
    private void dryguy$rotateShafts() {
        dryguy$shafts().forEach((side, shaft) -> updateRotation(shaft, side.getAxis()));
    }

    @Inject(method = "update", at = @At("HEAD"), cancellable = true)
    private void dryguy$update(CallbackInfo ci) {
        dryguy$rotateShafts();
        ci.cancel();
    }

    @Inject(method = "updateLight", at = @At("HEAD"), cancellable = true)
    private void dryguy$updateLight(CallbackInfo ci) {
        relight(pos, Stream.concat(dryguy$panels(), dryguy$shafts().values().stream()).toArray(FlatLit[]::new));
        ci.cancel();
    }

    @Inject(method = "remove", at = @At("HEAD"), cancellable = true)
    private void dryguy$remove(CallbackInfo ci) {
        Stream.concat(dryguy$panels(), dryguy$shafts().values().stream()).forEach(InstanceData::delete);
        ci.cancel();
    }
}
