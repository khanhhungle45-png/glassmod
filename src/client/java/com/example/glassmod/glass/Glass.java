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

    private static int lerp(int a, int b, float t) {
        return (int) (a + (b - a) * t);
    }

    private static int lerpRgb(int c1, int c2, float t) {
        int r = lerp((c1 >> 16) & 255, (c2 >> 16) & 255, t);
        int g = lerp((c1 >> 8) & 255, (c2 >> 8) & 255, t);
        int b = lerp(c1 & 255, c2 & 255, t);
        return (r << 16) | (g << 8) | b;
    }

    /** Hop bo goc, do trong suot chuyen dan tu aTop (tren) xuong aBot (duoi). */
    public static void roundedFillV(GuiGraphicsExtractor g, int x, int y, int w, int h, int r,
                                    int rgb, int aTop, int aBot) {
        r = Math.min(r, Math.min(w, h) / 2);
        for (int i = 0; i < h; i++) {
            float t = h <= 1 ? 0f : i / (float) (h - 1);
            int a = Math.max(0, Math.min(255, lerp(aTop, aBot, t)));
            int in = inset(i, h, r);
            g.fill(x + in, y + i, x + w - in, y + i + 1, (a << 24) | (rgb & 0xFFFFFF));
        }
    }

    /** Hop bo goc dac (ARGB). */
    public static void roundedFill(GuiGraphicsExtractor g, int x, int y, int w, int h, int r, int color) {
        r = Math.min(r, Math.min(w, h) / 2);
        for (int i = 0; i < h; i++) {
            int in = inset(i, h, r);
            g.fill(x + in, y + i, x + w - in, y + i + 1, color);
        }
    }

    /** Vien bo goc 1px, do sang giam dan tu tren xuong duoi. */
    public static void roundedBorderV(GuiGraphicsExtractor g, int x, int y, int w, int h, int r,
                                      int rgb, int aTop, int aBot) {
        r = Math.min(r, Math.min(w, h) / 2);
        for (int i = 0; i < h; i++) {
            float t = h <= 1 ? 0f : i / (float) (h - 1);
            int a = Math.max(0, Math.min(255, lerp(aTop, aBot, t)));
            int c = (a << 24) | (rgb & 0xFFFFFF);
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

    /** Mot tam kinh trong: amount 0..1 la do sang/xanh khi hover hoac focus. */
    public static void panel(GuiGraphicsExtractor g, int x, int y, int w, int h, int r, float amount) {
        int tint = lerpRgb(0xE6F2FF, 0x9ECCFF, amount);
        // than kinh: trong o duoi, dac hon o tren
        roundedFillV(g, x, y, w, h, r, tint, lerp(76, 135, amount), lerp(26, 72, amount));
        // vet sang phan chieu o nua tren
        roundedFillV(g, x + 2, y + 1, w - 4, Math.max(2, (int) (h * 0.45f)), Math.max(1, r - 2),
                0xFFFFFF, lerp(70, 100, amount), 0);
        // vien sang
        roundedBorderV(g, x, y, w, h, r, 0xFFFFFF, lerp(242, 255, amount), lerp(100, 165, amount));
    }
}
