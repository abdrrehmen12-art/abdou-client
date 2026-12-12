package com.fpsclient;

import java.io.IOException;

import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.GuiMultiplayer;
import net.minecraft.client.gui.GuiOptions;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiSelectWorld;
import net.minecraft.client.renderer.GlStateManager;
import net.minecraftforge.fml.client.GuiModList;

/** Clean title screen: gradient background, logo, five buttons. */
public class AbdoMainMenu extends GuiScreen {
    private static final String[] LABELS = {"Singleplayer", "Multiplayer", "Options", "Mods", "Quit Game"};
    private static final int BW = 200, BH = 24, GAP = 6;

    private int bx() { return width / 2 - BW / 2; }
    private int by(int i) { return height / 2 - 6 + i * (BH + GAP); }

    @Override
    public void drawScreen(int mx, int my, float pt) {
        drawGradientRect(0, 0, width, height, 0xFF0D0B18, 0xFF2B1552);
        FontRenderer fr = fontRendererObj;
        int cx = width / 2, cy = height / 2;

        Ui.logo(cx - 28, cy - 124, 56);

        String title = "ABDO CLIENT";
        float ts = 2.2F;
        GlStateManager.pushMatrix();
        GlStateManager.translate(cx - fr.getStringWidth(title) * ts / 2F, cy - 58, 0F);
        GlStateManager.scale(ts, ts, 1F);
        fr.drawString(title, 0, 0, 0xFFFFFF);
        GlStateManager.popMatrix();

        String sub = "Minecraft 1.8.9";
        fr.drawString(sub, cx - fr.getStringWidth(sub) / 2, cy - 32, Ui.MUTED);

        for (int i = 0; i < LABELS.length; i++) {
            Ui.button(fr, bx(), by(i), BW, BH, LABELS[i],
                    Ui.hit(mx, my, bx(), by(i), BW, BH), i == 0);
        }

        fr.drawString("Abdo Client 1.0", 6, height - 12, Ui.MUTED);
    }

    @Override
    protected void mouseClicked(int mx, int my, int btn) throws IOException {
        if (btn != 0) return;
        for (int i = 0; i < LABELS.length; i++) {
            if (!Ui.hit(mx, my, bx(), by(i), BW, BH)) continue;
            switch (i) {
                case 0: mc.displayGuiScreen(new GuiSelectWorld(this)); break;
                case 1: mc.displayGuiScreen(new GuiMultiplayer(this)); break;
                case 2: mc.displayGuiScreen(new GuiOptions(this, mc.gameSettings)); break;
                case 3: mc.displayGuiScreen(new GuiModList(this)); break;
                default: mc.shutdown(); break;
            }
            return;
        }
    }

    @Override
    protected void keyTyped(char c, int key) throws IOException {
        // ESC does nothing on the title screen
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }
}
