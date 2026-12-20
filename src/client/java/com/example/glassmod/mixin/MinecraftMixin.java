package com.example.glassmod.mixin;

import com.example.glassmod.glass.GlassTitleScreen;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.TitleScreen;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(Minecraft.class)
public class MinecraftMixin {
    @ModifyVariable(method = {"setScreenAndShow", "setScreen"}, at = @At("HEAD"), argsOnly = true)
    private Screen glassmod$replaceTitle(Screen screen) {
        return screen instanceof TitleScreen ? new GlassTitleScreen() : screen;
    }
}
