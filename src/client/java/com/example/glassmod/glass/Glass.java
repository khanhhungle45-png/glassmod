package com.example.glassmod.glass;

import net.minecraft.client.gui.GuiGraphicsExtractor;

/** Ve hop kinh bo goc bang tung dong fill() (khong phu thuoc shader). */
public final class Glass {
    private Glass() {}

    private static int inset(int i, int h, int r) {
        if (i >= r && i < h - r) return 0;
        double dy = i < r ? r - i - 0.5 : i - (h - r) + 0.5;
        return r - (int) Math.round(Math.sqrt(r * r - dy * dy));
    }

    /** Hop bo goc dac (mau ARGB). */
    public static void roundedFill(GuiGraphicsExtractor g, int x, int y, int w, int h, int r, int color) {
        r = Math.min(r, Math.min(w, h) / 2);
        for (int i = 0; i < h; i++) {
            int in = inset(i, h, r);
            g.fill(x + in, y + i, x + w - in, y + i + 1, color);
        }
    }

    /** Vien bo goc 1px: nua tren sang, nua duoi toi. */
    public static void roundedBorder(GuiGraphicsExtractor g, int x, int y, int w, int h, int r, int light, int dark) {
        r = Math.min(r, Math.min(w, h) / 2);
        for (int i = 0; i < h; i++) {
            int c = i < h / 2 ? light : dark;
            int in = inset(i, h, r);
            if (i == 0 || i == h - 1) {
                g.fill(x + in, y + i, x + w - in, y + i + 1, c);
                continue;
            }
            int toward = i < r ? inset(i - 1, h, r) : (i >= h - r ? inset(i + 1, h, r) : in);
            int len = Math.max(1, toward - in);
            g.fill(x + in, y + i, x + in + len, y + i + 1, c);
            g.fill(x + w - in - len, y + i, x + w - in, y + i + 1, c);
        }
    }

    /** Mot tam kinh hoan chinh; amount 0..1 la do sang khi hover/focus. */
    public static void panel(GuiGraphicsExtractor g, int x, int y, int w, int h, int r, float amount) {
        int fillA = (int) (0x28 + 0x30 * amount);
        roundedFill(g, x, y, w, h, r, (fillA << 24) | 0xFFFFFF);
        roundedFill(g, x + 2, y + 1, w - 4, Math.max(2, h / 3), Math.max(1, r - 2),
                ((int) (0x14 + 0x18 * amount) << 24) | 0xFFFFFF);
        int light = ((int) (0x90 + 0x60 * amount) << 24) | 0xFFFFFF;
        int dark = ((int) (0x30 + 0x30 * amount) << 24) | 0xFFFFFF;
        roundedBorder(g, x, y, w, h, r, light, dark);
    }
}
