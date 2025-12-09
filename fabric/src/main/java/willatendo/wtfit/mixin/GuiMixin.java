package willatendo.wtfit.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.LayeredDraw;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import willatendo.wtfit.client.WhatTheFuckIsThatLayer;

@Mixin(Gui.class)
public class GuiMixin {
    @Shadow
    @Final
    private LayeredDraw layers;

    @Inject(at = @At("TAIL"), method = "<init>")
    private void wtfit_GuiConstructor(Minecraft minecraft, CallbackInfo callbackInfo) {
        this.layers.add(new LayeredDraw().add(new WhatTheFuckIsThatLayer()), () -> true);
    }
}
