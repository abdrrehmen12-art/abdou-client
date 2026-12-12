package com.fpsclient;

import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;

/** Small drawing toolkit for the Abdo Client menus. */
public class Ui {
    public static final int ACCENT = 0xFF8B40F2;
    public static final int ACCENT_HOVER = 0xFFA566FF;
    public static final int BG = 0xF0161620;
    public static final int PANEL2 = 0xFF22222E;
    public static final int PANEL2_HOVER = 0xFF343446;
    public static final int MUTED = 0x9A9AAE;

    /** Filled rectangle with rounded corners (stepped, pixel-clean). */
    public static void rrect(int x, int y, int x2, int y2, int r, int c) {
        r = Math.max(0, Math.min(r, Math.min((y2 - y) / 2, (x2 - x) / 2)));
        Gui.drawRect(x, y + r, x2, y2 - r, c);
        for (int i = 0; i < r; i++) {
            double dy = r - i - 0.5;
            int inset = r - (int) Math.round(Math.sqrt(r * r - dy * dy));
            Gui.drawRect(x + inset, y + i, x2 - inset, y + i + 1, c);
            Gui.drawRect(x + inset, y2 - i - 1, x2 - inset, y2 - i, c);
        }
    }

    public static void outline(int x, int y, int x2, int y2, int c) {
        Gui.drawRect(x, y, x2, y + 1, c);
        Gui.drawRect(x, y2 - 1, x2, y2, c);
        Gui.drawRect(x, y, x + 1, y2, c);
        Gui.drawRect(x2 - 1, y, x2, y2, c);
    }

    public static boolean hit(int mx, int my, int x, int y, int w, int h) {
        return mx >= x && mx < x + w && my >= y && my < y + h;
    }

    public static void button(FontRenderer fr, int x, int y, int w, int h, String label,
                              boolean hover, boolean accent) {
        int c = accent ? (hover ? ACCENT_HOVER : ACCENT) : (hover ? PANEL2_HOVER : PANEL2);
        rrect(x, y, x + w, y + h, 4, c);
        fr.drawString(label, x + (w - fr.getStringWidth(label)) / 2, y + (h - 8) / 2, 0xFFFFFF);
    }

    public static void toggle(int x, int y, boolean on) {
        rrect(x, y, x + 26, y + 12, 6, on ? ACCENT : 0xFF3A3A48);
        int kx = on ? x + 16 : x + 2;
        rrect(kx, y + 2, kx + 8, y + 10, 4, 0xFFFFFFFF);
    }

    /** The Abdo logo: a purple rounded tile with a clean geometric "A". */
    public static void logo(int x, int y, int s) {
        rrect(x, y, x + s, y + s, Math.max(3, s / 4), ACCENT);
        rrect(x, y, x + s, y + s / 2, Math.max(3, s / 4), 0x22FFFFFF); // soft highlight

        int top = y + s / 5;
        int h = s - 2 * (s / 5);
        int cx = x + s / 2;
        int stroke = Math.max(2, s / 9);
        int spread = (int) (s * 0.27F);
        int barRow = (int) (h * 0.62F);
        int barH = Math.max(1, s / 12);

        for (int i = 0; i < h; i++) {
            float f = h <= 1 ? 0F : (float) i / (h - 1);
            int half = (int) (f * spread);
            int lx = cx - half - stroke / 2;
            int rx = cx + half - stroke / 2;
            Gui.drawRect(lx, top + i, lx + stroke, top + i + 1, 0xFFFFFFFF);
            Gui.drawRect(rx, top + i, rx + stroke, top + i + 1, 0xFFFFFFFF);
            if (i >= barRow && i < barRow + barH) {
                Gui.drawRect(cx - half, top + i, cx + half, top + i + 1, 0xFFFFFFFF);
            }
        }
    }

    /** Logo + "ABDO" title + subtitle, with a divider underneath. */
    public static void header(FontRenderer fr, int px, int py, int pw, String subtitle) {
        logo(px + 12, py + 12, 28);
        GlStateManager.pushMatrix();
        GlStateManager.translate(px + 48, py + 13, 0);
        GlStateManager.scale(1.5F, 1.5F, 1F);
        fr.drawString("ABDO", 0, 0, 0xFFFFFF);
        GlStateManager.popMatrix();
        fr.drawString(subtitle, px + 48, py + 29, MUTED);
        Gui.drawRect(px + 12, py + 47, px + pw - 12, py + 48, 0x22FFFFFF);
    }
}
