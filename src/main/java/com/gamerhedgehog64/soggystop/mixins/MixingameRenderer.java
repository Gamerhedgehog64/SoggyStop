package com.gamerhedgehog64.soggystop.mixins;

import com.gamerhedgehog64.soggystop.Config;
import com.gamerhedgehog64.soggystop.client.HitstopGui;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import com.gamerhedgehog64.soggystop.SoggyStopClient;

@Mixin(net.minecraft.client.renderer.GameRenderer.class)
public class MixingameRenderer {


    @Inject(method = "render", at = @At("HEAD"), cancellable = true)
    void onRender(CallbackInfo ci){
        if(!Config.ENABLED.get()){
            return;
        }
        if(SoggyStopClient.getShouldRenderHitstop() && HitstopGui.isVisible()){
            ci.cancel();
        }
    }
}
