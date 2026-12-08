package com.enderdevelopment.wasteland;

import net.fabricmc.api.ModInitializer;

public final class WastelandMod implements ModInitializer {
    public static final String MOD_ID = "wasteland";

    @Override
    public void onInitialize() {
        ModItems.init();
        SurvivalCommands.init();
        SurvivalEvents.init();
    }
}
