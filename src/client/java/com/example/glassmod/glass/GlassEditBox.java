package com.example.glassmod.glass;

import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.network.chat.Component;

public class GlassEditBox extends EditBox {
    private float focus = 0f;

    public GlassEditBox(Font font, int x, int y, int w, int h, Component msg) {
        super(font, x, y, w, h, msg);
        this.setBordered(false);
    }

    // LUU Y: ten ham co the khac (xem lop cha EditBox/AbstractWidget).
    @Override
    public void extractWidgetRenderState(GuiGraphicsExtractor g, int mx, int my, float delta) {
        focus += ((isFocused() ? 1f : 0f) - focus) * 0.25f;
        Glass.panel(g, getX(), getY(), getWidth(), getHeight(), 5, focus);
        super.extractWidgetRenderState(g, mx, my, delta);
    }
}
