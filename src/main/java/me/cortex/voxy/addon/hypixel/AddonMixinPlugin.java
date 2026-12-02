package me.cortex.voxy.addon.hypixel;

import net.fabricmc.loader.api.FabricLoader;
import org.objectweb.asm.tree.ClassNode;
import org.spongepowered.asm.mixin.extensibility.IMixinConfigPlugin;
import org.spongepowered.asm.mixin.extensibility.IMixinInfo;

import java.util.List;
import java.util.Set;

public class AddonMixinPlugin implements IMixinConfigPlugin {
    private static final String PIPELINE_MANAGER_MIXIN = "me.cortex.voxy.addon.hypixel.mixin.iris.MixinPipelineManager";
    private static final String FLASHBACK_META_MIXIN = "me.cortex.voxy.addon.hypixel.mixin.flashback.MixinFlashbackMeta";

    @Override
    public void onLoad(String mixinPackage) {
    }

    @Override
    public String getRefMapperConfig() {
        return null;
    }

    @Override
    public boolean shouldApplyMixin(String targetClassName, String mixinClassName) {
        if (PIPELINE_MANAGER_MIXIN.equals(mixinClassName)) {
            return FabricLoader.getInstance().isModLoaded("iris");
        }
        if (FLASHBACK_META_MIXIN.equals(mixinClassName)) {
            return FabricLoader.getInstance().isModLoaded("flashback");
        }
        return true;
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
