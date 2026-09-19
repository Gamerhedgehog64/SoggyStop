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

    static final ModConfigSpec SPEC = BUILDER.build();
}
