package io.github.retried.dryguyessentials;

import java.util.List;
import java.util.Map;
import java.util.Set;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

/** Turns off the mixins of a fix whose mods are missing. Every mixin config belongs to one fix, named by its package. */
public class FixMixinPlugin implements IMixinConfigPlugin {

    /** Mixins that need one more mod than the rest of their fix. */
    private static final Map<String, String> EXTRA_MODS = Map.of(
            "CraftingCalculationMixin", "ae2",
            "TickHandlerMixin", "ae2",
            "ScheduleRuntimeMixin", "create",
            "ModularModelLoaderInvoker", "tetra",
            "BackpackBehaviourMixin", "sophisticatedbackpacks",
            "CompactingHandlerMixin", "storagedrawers",
            "DrawersHandlerHelperMixin", "storagedrawers",
            "NormalDrawerHandlerMixin", "storagedrawers");

    private boolean active;

    @Override
    public void onLoad(String mixinPackage) {
        String fixPackage = mixinPackage.substring(0, mixinPackage.lastIndexOf('.'));
        active = Fix.ofPackage(fixPackage.substring(fixPackage.lastIndexOf('.') + 1)).isActive();
    }

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        String extraMod = EXTRA_MODS.get(mixinClassName.substring(mixinClassName.lastIndexOf('.') + 1));
        return active && (extraMod == null || Fix.isLoaded(extraMod));
    }

    @Override
    public String getRefMapperConfig() {
        return null;
    }

    @Override
    public void acceptTargets(Set<String> myTargets, Set<String> otherTargets) {
    }

    @Override
    public List<String> getMixins() {
        return null;
    }

    @Override
    public void preApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
    }

    @Override
    public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
    }
}
