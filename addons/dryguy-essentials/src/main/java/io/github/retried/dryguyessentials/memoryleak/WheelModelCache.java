package io.github.retried.dryguyessentials.memoryleak;

import java.lang.reflect.Method;
import java.util.Map;
import org.apache.logging.log4j.LogManager;
import org.valkyrienskies.eureka.blockentity.renderer.WheelModels;

/**
 * Eureka looks up its helm wheels on first use through the event of the first model load, which holds all models of
 * the game. Looking the wheels up at once gives the same result, and then the event is no longer needed.
 */
public final class WheelModelCache {
    private static boolean done;

    private WheelModelCache() {
    }

    public static void resolve() {
        if (done) {
            return;
        }
        done = true;
        try {
            Method models = WheelModels.class.getDeclaredMethod("getModels");
            models.setAccessible(true);
            for (Object wheel : ((Map<?, ?>) models.invoke(WheelModels.INSTANCE)).values()) {
                Method model = wheel.getClass().getMethod("getModel");
                model.setAccessible(true);
                model.invoke(wheel);
            }
            WheelModels.INSTANCE.setModelGetter(type -> null);
        } catch (ReflectiveOperationException | RuntimeException e) {
            LogManager.getLogger("Dryguy Essentials/memory leak").warn("Cannot release the models kept by Eureka", e);
        }
    }
}
