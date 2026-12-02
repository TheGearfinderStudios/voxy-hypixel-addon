package me.cortex.voxy.addon.hypixel.mixin.vanilla;

import me.cortex.voxy.addon.hypixel.HypixelManager;
import net.minecraft.client.multiplayer.ClientLevel;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

// MC 26.2+: setLevel lives on LevelExtractor. Still the case on 26.3.
// remap=false + explicit descriptor: no refmap, Minecraft ships native Mojmap names.
@Mixin(targets = "net.minecraft.client.renderer.extract.LevelExtractor", remap = false, priority = 2000)
public class MixinLevelExtractor {
    @Inject(method = "setLevel(Lnet/minecraft/client/multiplayer/ClientLevel;)V", at = @At("HEAD"), remap = false, require = 0)
    private void voxy_hypixel_addon$beginLevelTransition(ClientLevel level, CallbackInfo ci) {
        HypixelManager.beginLevelTransition();
    }
}

