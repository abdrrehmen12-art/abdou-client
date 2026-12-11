package com.fpsclient;

import java.io.IOException;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;

public class EmoteGui extends GuiScreen {
    private static final int STOP_ID = 100;

    @Override
    public void initGui() {
        buttonList.clear();
        Emotes.Emote[] all = Emotes.Emote.values();
        int top = height / 2 - (all.length * 24 + 24) / 2;
        for (int i = 0; i < all.length; i++) {
            buttonList.add(new GuiButton(i, width / 2 - 75, top + i * 24, 150, 20, all[i].label));
        }
        buttonList.add(new GuiButton(STOP_ID, width / 2 - 75, top + all.length * 24 + 4, 150, 20, "Stop emote"));
    }

    @Override
    protected void actionPerformed(GuiButton b) throws IOException {
        if (b.id == STOP_ID) Emotes.stop();
        else Emotes.start(Emotes.Emote.values()[b.id]);
        mc.displayGuiScreen(null);
    }

    @Override
    public void drawScreen(int mx, int my, float pt) {
        drawDefaultBackground();
        drawCenteredString(fontRendererObj, "Emotes", width / 2, height / 2 - 80, 0xFFFFFF);
        super.drawScreen(mx, my, pt);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }
}
