package me.cortex.voxy.addon.hypixel.mixin;

import me.cortex.voxy.addon.hypixel.HypixelManager;
import net.minecraft.client.multiplayer.ClientLevel;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// Pre-26.2 fallback. setLevel moved to LevelExtractor and is still absent on LevelRenderer in 26.3,
// so this injection is a silent no-op (string target, require = 0).
@Mixin(targets = "net.minecraft.client.renderer.LevelRenderer", remap = false, priority = 2000)
public class MixinLevelRenderer {
    @Inject(method = "setLevel(Lnet/minecraft/client/multiplayer/ClientLevel;)V", at = @At("HEAD"), remap = false, require = 0)
    private void voxy_hypixel_addon$beginLevelTransition(ClientLevel level, CallbackInfo ci) {
        HypixelManager.beginLevelTransition();
    }
}
