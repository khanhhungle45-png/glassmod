package com.example.glassmod.mixin;

import com.example.glassmod.glass.GlassTitleScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.TitleScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(TitleScreen.class)
public class TitleScreenMixin {
    @Inject(method = "init", at = @At("HEAD"), cancellable = true)
    private void glassmod$swap(CallbackInfo ci) {
        Minecraft.getInstance().setScreenAndShow(new GlassTitleScreen());
        ci.cancel();
    }
}
