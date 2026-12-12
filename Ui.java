package com.fpsclient;

import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraft.client.renderer.Tessellator;
import net.minecraft.client.renderer.WorldRenderer;
import net.minecraft.client.renderer.vertex.DefaultVertexFormats;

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

    /** The Abdo logo: a white rounded tile with a clean, sharp "A" cut into it. */
    public static void logo(int x, int y, int s) {
        rrect(x, y, x + s, y + s, Math.max(3, s / 4), 0xFFFFFFFF);

        float top = y + s * 0.22F, bot = y + s * 0.78F, cx = x + s / 2F;
        float half = s * 0.25F, t = s * 0.15F;
        int ink = 0xFF15111F;
        // left leg, right leg (bottom-left, bottom-right, top-right, top-left)
        quad(cx - half - t / 2, bot, cx - half + t / 2, bot, cx + t / 2, top, cx - t / 2, top, ink);
        quad(cx + half - t / 2, bot, cx + half + t / 2, bot, cx + t / 2, top, cx - t / 2, top, ink);
        // crossbar
        float yb = top + (bot - top) * 0.62F, hw = half * 0.62F, bh = Math.max(1F, s * 0.075F);
        quad(cx - hw, yb + bh, cx + hw, yb + bh, cx + hw, yb, cx - hw, yb, ink);
    }

    private static void quad(float x1, float y1, float x2, float y2, float x3, float y3,
                             float x4, float y4, int c) {
        int a = c >>> 24 & 255, r = c >> 16 & 255, g = c >> 8 & 255, b = c & 255;
        GlStateManager.enableBlend();
        GlStateManager.disableTexture2D();
        GlStateManager.tryBlendFuncSeparate(770, 771, 1, 0);
        Tessellator tess = Tessellator.getInstance();
        WorldRenderer w = tess.getWorldRenderer();
        w.begin(7, DefaultVertexFormats.POSITION_COLOR);
        w.pos(x1, y1, 0).color(r, g, b, a).endVertex();
        w.pos(x2, y2, 0).color(r, g, b, a).endVertex();
        w.pos(x3, y3, 0).color(r, g, b, a).endVertex();
        w.pos(x4, y4, 0).color(r, g, b, a).endVertex();
        tess.draw();
        GlStateManager.enableTexture2D();
        GlStateManager.disableBlend();
    }

    public static void circle(int cx, int cy, int r, int c) {
        rrect(cx - r, cy - r, cx + r, cy + r, r, c);
    }

    /** Multiply the alpha channel of an ARGB colour. */
    public static int alpha(int c, float a) {
        int na = (int) ((c >>> 24 & 255) * Math.max(0F, Math.min(1F, a)));
        return (na << 24) | (c & 0xFFFFFF);
    }

    public static int lerp(int c1, int c2, float t) {
        int out = 0;
        for (int sh = 24; sh >= 0; sh -= 8) {
            int a = c1 >>> sh & 255, b = c2 >>> sh & 255;
            out |= ((int) (a + (b - a) * t) & 255) << sh;
        }
        return out;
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
