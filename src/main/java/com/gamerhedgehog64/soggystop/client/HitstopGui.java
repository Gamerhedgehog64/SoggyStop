package com.gamerhedgehog64.soggystop.client;

import com.gamerhedgehog64.soggystop.Config;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.resources.ResourceLocation;

public class HitstopGui {

    private static boolean visible = true;

    public static boolean isVisible(){
        return visible;
    }

    public static void setVisible(boolean isVisible){
        visible = isVisible;
    }

    public static void render(GuiGraphics guiGraphics, DeltaTracker deltaTracker) {
        if(!visible || Minecraft.getInstance().options.hideGui){
            return;
        }
        if(Config.SOGGY.get()){
            RenderSystem.enableBlend();
            guiGraphics.blitSprite(ResourceLocation.fromNamespaceAndPath("soggystop","soggycat"),0,0,guiGraphics.guiWidth(),guiGraphics.guiHeight());
            RenderSystem.disableBlend();
        }
            guiGraphics.fill(0,0,guiGraphics.guiWidth(),guiGraphics.guiHeight(),0x50FFFFFF);
    }
}
