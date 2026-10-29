package com.gamerhedgehog64.soggystop.client;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;



public class SoundEffects {

    public static final DeferredRegister<SoundEvent> SOUND_EVENTS =
            DeferredRegister.create(BuiltInRegistries.SOUND_EVENT, "soggystop");

    public static final DeferredHolder<SoundEvent, SoundEvent> UK_HITSTOP_SOUND = SOUND_EVENTS.register(
            "ultrakill_hitstop",
            () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath("soggystop","ultrakill_hitstop"))
    );
}
