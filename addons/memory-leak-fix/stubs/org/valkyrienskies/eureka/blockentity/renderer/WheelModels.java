package org.valkyrienskies.eureka.blockentity.renderer;

import java.util.function.Function;
import net.minecraft.client.resources.model.BakedModel;
import org.valkyrienskies.eureka.block.IWoodType;

public final class WheelModels {
    public static final WheelModels INSTANCE = null;

    public void setModelGetter(Function<IWoodType, BakedModel> getter) {
        throw new AssertionError();
    }
}
