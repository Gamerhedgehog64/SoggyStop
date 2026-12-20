package com.gamerhedgehog64.soggystop;

import com.gamerhedgehog64.soggystop.client.HitstopGui;
import com.gamerhedgehog64.soggystop.client.SoundEffects;
import net.minecraft.client.gui.LayeredDraw;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.*;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.entity.living.LivingShieldBlockEvent;
import net.neoforged.neoforge.event.entity.player.AttackEntityEvent;
import net.neoforged.neoforge.event.entity.player.CriticalHitEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;


import static net.minecraft.world.entity.EntityType.PLAYER;

// This class will not load on dedicated servers. Accessing client side code from here is safe.
@Mod(value = SoggyStop.MOD_ID, dist = Dist.CLIENT)
// You can use EventBusSubscriber to automatically register all static methods in the class annotated with @SubscribeEvent
@EventBusSubscriber(modid = SoggyStop.MOD_ID, value = Dist.CLIENT)
public class SoggyStopClient {
    private static final Logger log = LoggerFactory.getLogger(SoggyStopClient.class);

    private static boolean shouldRenderHitstop = false;
    private static int delay_remaining;

    public SoggyStopClient(IEventBus modEventBus, ModContainer container) {
        // Allows NeoForge to create a config screen for this mod's configs.
        // The config screen is accessed by going to the Mods screen > clicking on your mod > clicking on config.
        // Do not forget to add translations for your config options to the en_us.json file.
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
        NeoForge.EVENT_BUS.addListener(this::onCrit);
        NeoForge.EVENT_BUS.addListener(this::onClientTick);
        NeoForge.EVENT_BUS.addListener(this::onPlayerAttack);
        NeoForge.EVENT_BUS.addListener(this::onShieldBlock);
        SoundEffects.SOUND_EVENTS.register(modEventBus);

        modEventBus.addListener(this::guiRegister);
    }

    @SubscribeEvent
    static void onClientSetup(FMLClientSetupEvent event) {

    }
    public static final LayeredDraw.Layer SOGGYLAYER = (GuiGraphics, DeltaTracker) ->{
        if(shouldRenderHitstop){
            HitstopGui.setVisible(true);
            HitstopGui.render(GuiGraphics,DeltaTracker);
        }
        else {
            HitstopGui.setVisible(false);
        }

    };

    private void playSoundEffects(Player source) {
        Enum<Config.hitstop_sounds> sound_effect = Config.SOUND_EFFECT.get();
        switch (sound_effect.toString()) {
            case "ANVIL_LAND" ->
                    source.playSound(SoundEvents.ANVIL_LAND, Config.SOUND_EFFECT_VOLUME.get().floatValue(), 1);
            case "TRIDENT_THUNDER" ->
                    source.playSound(SoundEvents.TRIDENT_THUNDER.value(), Config.SOUND_EFFECT_VOLUME.get().floatValue(), 1);
            case "IRON_GOLEM_REPAIR" ->
                    source.playSound(SoundEvents.IRON_GOLEM_REPAIR, Config.SOUND_EFFECT_VOLUME.get().floatValue(), 1);
            case "SHIELD_BLOCK" ->
                    source.playSound(SoundEvents.SHIELD_BLOCK, Config.SOUND_EFFECT_VOLUME.get().floatValue(), 1);
        }
    }
    private void playSoundEffects(Entity source) {
        Enum<Config.hitstop_sounds> sound_effect = Config.SOUND_EFFECT.get();
        switch (sound_effect.toString()) {
            case "ANVIL_LAND" ->
                    source.playSound(SoundEvents.ANVIL_LAND, Config.SOUND_EFFECT_VOLUME.get().floatValue(), 1);
            case "TRIDENT_THUNDER" ->
                    source.playSound(SoundEvents.TRIDENT_THUNDER.value(), Config.SOUND_EFFECT_VOLUME.get().floatValue(), 1);
            case "IRON_GOLEM_REPAIR" ->
                    source.playSound(SoundEvents.IRON_GOLEM_REPAIR, Config.SOUND_EFFECT_VOLUME.get().floatValue(), 1);
            case "SHIELD_BLOCK" ->
                    source.playSound(SoundEvents.SHIELD_BLOCK, Config.SOUND_EFFECT_VOLUME.get().floatValue(), 1);
        }
    }

    private void guiRegister(RegisterGuiLayersEvent event) {
        event.registerAboveAll(ResourceLocation.parse("soggystop:soggylayer"), SOGGYLAYER);
    }
    private void onCrit(CriticalHitEvent event) {
        if(Config.CAUSE.get().equals(Config.histop_causes.CRITICAL_HIT)){
            if(event.isCriticalHit()){
                delay_remaining = Config.HITSTOP_TIME.get();
                shouldRenderHitstop = true;
                if(Config.SOUND_EFFECTS_ENABLED.get()){
                    playSoundEffects(event.getEntity());
                }

            }
        }
    }
    private void onPlayerAttack(AttackEntityEvent event){
        if(Config.CAUSE.get().equals(Config.histop_causes.ALL_ATTACKS)){
            delay_remaining = Config.HITSTOP_TIME.get();
            shouldRenderHitstop = true;
            if(Config.SOUND_EFFECTS_ENABLED.get()){
                playSoundEffects(event.getEntity());
            }
        }
    }
    private void onShieldBlock(LivingShieldBlockEvent event){
        if(Config.CAUSE.get().equals(Config.histop_causes.SHIELD_BLOCK) && event.getEntity().getType() == PLAYER && event.getBlocked()){
            delay_remaining = Config.HITSTOP_TIME.get();
            shouldRenderHitstop = true;
            if(Config.SOUND_EFFECTS_ENABLED.get()){
                playSoundEffects(event.getEntity());
            }
        }
    }
    private void onClientTick(ClientTickEvent.Pre event){
        if(delay_remaining>0){
            delay_remaining--;
        }
        else {
            shouldRenderHitstop = false;

        }
    }
    public static boolean getShouldRenderHitstop() {
        return shouldRenderHitstop;
    }
}
