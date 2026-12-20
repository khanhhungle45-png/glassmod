package com.example.glassmod.glass;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.multiplayer.JoinMultiplayerScreen;
import net.minecraft.client.gui.screens.options.OptionsScreen;
import net.minecraft.client.gui.screens.worldselection.SelectWorldScreen;
import net.minecraft.network.chat.Component;

public class GlassTitleScreen extends Screen {
    public GlassTitleScreen() {
        super(Component.literal("Menu"));
    }

    @Override
    protected void init() {
        Minecraft mc = Minecraft.getInstance();
        int w = 200, h = 24, x = this.width / 2 - w / 2, y = this.height / 2 - 40;

        addRenderableWidget(new GlassButton(x, y, w, h,
                Component.translatable("menu.singleplayer"),
                b -> mc.setScreenAndShow(new SelectWorldScreen(this))));
        addRenderableWidget(new GlassButton(x, y + 30, w, h,
                Component.translatable("menu.multiplayer"),
                b -> mc.setScreenAndShow(new JoinMultiplayerScreen(this))));
        addRenderableWidget(new GlassButton(x, y + 60, w, h,
                Component.translatable("menu.options"),
                b -> mc.setScreenAndShow(new OptionsScreen(this, mc.options))));
        addRenderableWidget(new GlassButton(x, y + 90, w, h,
                Component.translatable("menu.quit"),
                b -> mc.stop()));
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor g, int mx, int my, float delta) {
        super.extractRenderState(g, mx, my, delta);
        g.centeredText(this.font, Component.literal("Liquid Glass"),
                this.width / 2, this.height / 2 - 70, 0xFFFFFFFF);
    }
}
