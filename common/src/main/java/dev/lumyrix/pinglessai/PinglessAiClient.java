package dev.lumyrix.pinglessai;

import dev.lumyrix.pinglessai.config.PinglessConfig;
import dev.lumyrix.lumlib.api.LumConfigContainer;
import dev.lumyrix.lumlib.api.LumLib;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.loader.api.FabricLoader;

public class PinglessAiClient implements ClientModInitializer {

    public static final String MOD_ID = "pinglessai";
    @Override
    public void onInitializeClient() {
        if (!FabricLoader.getInstance().isModLoaded("lumlib")) {
            throw new IllegalStateException("LumLib is required by PingLess Attack Indicator");
        }
        LumConfigContainer config = LumLib.registerMod("pinglessai", "PingLess Attack Indicator");
        config.addBoolean("enabled", "Enabled", "Use the client-side attack cooldown indicator.", true,
                PinglessConfig::setEnabled, PinglessConfig::isEnabled);
        config.build();
    }
}
