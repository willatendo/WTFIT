package willatendo.wtfit.client;

import net.fabricmc.api.ClientModInitializer;

public class WTFITFabricClient implements ClientModInitializer {
    @Override
    public void onInitializeClient() {
        VanillaBootstrap.initVanilla();
    }
}
