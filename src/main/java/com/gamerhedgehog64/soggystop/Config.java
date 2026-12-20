package com.gamerhedgehog64.soggystop;


import net.neoforged.neoforge.common.ModConfigSpec;



// An example config class. This is not required, but it's a good idea to have one to keep your config organized.
// Demonstrates how to use Neo's config APIs
public class Config {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue ENABLED = BUILDER
            .comment("Enables Hitstop")
            .define("hitstop_enabled",true);
    public static final ModConfigSpec.BooleanValue SOGGY = BUILDER
            .comment("Enables Sogs")
            .define("sogs_enabled", false);
    public static final ModConfigSpec.IntValue HITSTOP_TIME =  BUILDER
            .comment("How long(In ticks) to hitstop for.")
            .defineInRange("hitstop_ticks",2,1,300);
    public enum histop_causes {CRITICAL_HIT, ALL_ATTACKS, SHIELD_BLOCK}
    public static final ModConfigSpec.EnumValue<histop_causes> CAUSE = BUILDER
            .comment("What causes hitstop to occur.")
            .defineEnum("hitstop_cause", histop_causes.CRITICAL_HIT);
    public static final ModConfigSpec.BooleanValue SOUND_EFFECTS_ENABLED = BUILDER
            .comment("Toggles a sound effect to play when you hitstop.")
            .define("sound_effects_enabled",true);
    public enum hitstop_sounds {TRIDENT_THUNDER, IRON_GOLEM_REPAIR, ANVIL_LAND, SHIELD_BLOCK}
    public static final ModConfigSpec.EnumValue<hitstop_sounds> SOUND_EFFECT = BUILDER
            .comment("Specifies a sound event to play when hitstop occurs.")
            .defineEnum("hitstop_sounds", hitstop_sounds.ANVIL_LAND);
    public static final ModConfigSpec.DoubleValue SOUND_EFFECT_VOLUME = BUILDER
            .comment("The volume to play hitstop sounds at.")
            .defineInRange("sound_effect_volume",0.5,0.1,1.0);

    static final ModConfigSpec SPEC = BUILDER.build();
}
