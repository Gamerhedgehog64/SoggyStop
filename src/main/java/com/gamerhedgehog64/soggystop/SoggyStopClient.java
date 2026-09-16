package com.gamerhedgehog64.soggystop;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.player.CriticalHitEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

// This class will not load on dedicated servers. Accessing client side code from here is safe.
@Mod(value = SoggyStop.MOD_ID, dist = Dist.CLIENT)
// You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
@EventBusSubscriber(modid = SoggyStop.MOD_ID, value = Dist.CLIENT)
public class SoggyStopClient {
    private static final Logger log = LoggerFactory.getLogger(SoggyStopClient.class);

    public SoggyStopClient(IEventBus modEventBus, ModContainer container) {
        // Allows NeoForge to create a config screen for this mod's configs.
        // The config screen is accessed by going to the Mods screen > clicking on your mod > clicking on config.
        // Do not forget to add translations for your config options to the en_us.json file.
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
        NeoForge.EVENT_BUS.addListener(this::onCrit);

        modEventBus.addListener(this::guiRegister);
    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {

    }
    private void guiRegister(RegisterGuiLayersEvent event) {

    }
    private void onCrit(CriticalHitEvent event) {
        log.info("soggy");
    }
}
