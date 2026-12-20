package com.example.glassmod.glass;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.Component;

public class GlassButton extends Button {
    private float hover = 0f;

    public GlassButton(int x, int y, int w, int h, Component msg, OnPress onPress) {
        super(x, y, w, h, msg, onPress, DEFAULT_NARRATION);
    }

    // LUU Y: ten ham nay co the khac tren 26.3. Neu bao loi "does not override",
    // Ctrl+click vao Button/AbstractButton, tim ham "extract..." ve nut roi doi ten.
    @Override
    protected void extractContents(GuiGraphicsExtractor g, int mouseX, int mouseY, float delta) {
        float target = (isHoveredOrFocused() && active) ? 1f : 0f;
        hover += (target - hover) * 0.25f;

        Glass.panel(g, getX(), getY(), getWidth(), getHeight(), 6, hover);
        var font = Minecraft.getInstance().font;
        int color = active ? 0xFFFFFFFF : 0x80FFFFFF;
        g.centeredText(font, getMessage(), getX() + getWidth() / 2,
                getY() + (getHeight() - 8) / 2, color);
    }
}
