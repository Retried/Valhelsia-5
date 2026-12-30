package io.github.retried.dryguyessentials;

import io.github.retried.dryguyessentials.dynamicmodels.DynamicModels;
import io.github.retried.dryguyessentials.malumparticles.ParticleTypes;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

/** Turns off the mixins of a fix whose mods are missing. Every mixin config belongs to one fix, named by its package. */
public class FixMixinPlugin implements IMixinConfigPlugin {

    /** Mixins that need one more mod than the rest of their fix. */
    private static final Map<String, String> EXTRA_MODS = Map.ofEntries(
            Map.entry("CraftingCalculationMixin", "ae2"),
            Map.entry("TickHandlerMixin", "ae2"),
            Map.entry("ScheduleRuntimeMixin", "create"),
            Map.entry("ConnectedTexturesBakeryMixin", "connectedness"),
            Map.entry("ConnectednessWarningMixin", "connectedness"),
            Map.entry("CTMPropertiesLoaderAccessor", "connectedness"),
            Map.entry("ModelBakeryHelpersMixin", "connectedness"),
            Map.entry("ModularModelLoaderInvoker", "tetra"),
            Map.entry("BackpackBehaviourMixin", "sophisticatedbackpacks"),
            Map.entry("CompactingHandlerMixin", "storagedrawers"),
            Map.entry("DrawersHandlerHelperMixin", "storagedrawers"),
            Map.entry("NormalDrawerHandlerMixin", "storagedrawers"),
            Map.entry("AmmoContainerMixin", "createbigcannons"),
            Map.entry("AmmoContainerWrapperMixin", "createbigcannons"),
            Map.entry("MultiblockAwareGuiContainerMixin", "immersivepetroleum"),
            Map.entry("StorageInventoryMixin", "engineersdecor"),
            Map.entry("WorldMapSessionMixin", "xaeroworldmap"),
            Map.entry("IOThreadWorkerMixin", "openpartiesandclaims"),
            Map.entry("InventoryEffectRendererMixin", "jei"),
            Map.entry("PotionRendererMixin", "inventoryhud"),
            Map.entry("VanillaPluginMixin", "emi"));

    private Fix fix;

    @Override
    public void onLoad(String mixinPackage) {
        String fixPackage = mixinPackage.substring(0, mixinPackage.lastIndexOf('.'));
        fix = Fix.ofPackage(fixPackage.substring(fixPackage.lastIndexOf('.') + 1));
    }

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        String extraMod = EXTRA_MODS.get(mixinClassName.substring(mixinClassName.lastIndexOf('.') + 1));
        return fix.isActive() && (extraMod == null || Fix.isLoaded(extraMod))
                && (fix != Fix.DYNAMIC_MODELS || DynamicModels.isEnabled());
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
        if (mixinClassName.endsWith(".MalumParticlesMixin")) {
            ParticleTypes.update(targetClass);
        }
    }

    @Override
    public void postApply(String targetClassName, ClassNode targetClass, String mixinClassName, IMixinInfo mixinInfo) {
    }
}
