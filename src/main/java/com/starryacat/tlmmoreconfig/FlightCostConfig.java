package com.starryacat.tlmmoreconfig;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class FlightCostConfig {
    private static final ModConfigSpec.Builder BUILDER = new ModConfigSpec.Builder();

    public static final ModConfigSpec.BooleanValue ENABLED = BUILDER
            .comment("Whether broom flight requires payment.")
            .translation(TlmMoreConfig.MOD_ID + ".configuration.enabled")
            .define("enabled", true);

    public static final ModConfigSpec.EnumValue<FlightCostMode> MODE = BUILDER
            .comment("Choose which resource is consumed: HUNGER, FAVORABILITY, or EXPERIENCE_LEVEL.")
            .translation(TlmMoreConfig.MOD_ID + ".configuration.mode")
            .defineEnum("mode", FlightCostMode.EXPERIENCE_LEVEL);

    public static final ModConfigSpec.IntValue AMOUNT = BUILDER
            .comment("Amount consumed at each payment. Units depend on mode: food points, favorability points, or experience levels.")
            .translation(TlmMoreConfig.MOD_ID + ".configuration.amount")
            .defineInRange("amount", 1, 1, 100);

    public static final ModConfigSpec.IntValue INTERVAL_TICKS = BUILDER
            .comment("Number of airborne ticks between payments. 20 ticks equal one second.")
            .translation(TlmMoreConfig.MOD_ID + ".configuration.intervalTicks")
            .defineInRange("intervalTicks", 400, 1, 72000);

    public static final ModConfigSpec SPEC = BUILDER.build();

    private FlightCostConfig() {
    }
}
