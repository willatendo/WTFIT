package willatendo.wtfit.client.event;

import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;
import net.neoforged.neoforge.client.event.RegisterGuiLayersEvent;
import willatendo.wtfit.client.VanillaBootstrap;
import willatendo.wtfit.client.WhatTheFuckIsThatLayer;
import willatendo.wtfit.server.utils.WTFITUtils;

@EventBusSubscriber(modid = WTFITUtils.ID, value = Dist.CLIENT)
public class ClientEvents {
    @SubscribeEvent
    public static void fmlClientSetupEvent(FMLClientSetupEvent event) {
        VanillaBootstrap.initVanilla();
    }

    @SubscribeEvent
    public static void registerGuiLayersEvent(RegisterGuiLayersEvent event) {
        event.registerAboveAll(WTFITUtils.resource("what_the_fuck_is_that"), new WhatTheFuckIsThatLayer());
    }
}
