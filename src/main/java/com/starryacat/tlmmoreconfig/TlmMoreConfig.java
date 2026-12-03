package com.starryacat.tlmmoreconfig;

import net.neoforged.fml.common.Mod;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.config.ModConfig;

/** Entry point for the Touhou Little Maid: More Config mod. */
@Mod(TlmMoreConfig.MOD_ID)
public final class TlmMoreConfig {
    public static final String MOD_ID = "tlm_more_config";

    public TlmMoreConfig(ModContainer modContainer) {
        modContainer.registerConfig(ModConfig.Type.SERVER, FlightCostConfig.SPEC);
    }
}
