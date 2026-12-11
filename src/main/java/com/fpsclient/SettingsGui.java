package com.fpsclient;

import java.io.IOException;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiScreen;

public class SettingsGui extends GuiScreen {

    private static String onOff(boolean b) {
        return b ? "ON" : "OFF";
    }

    private String label(int id) {
        switch (id) {
            case 0: return "FPS counter: " + onOff(Settings.showFps);
            case 1: return "CPS counter: " + onOff(Settings.showCps);
            case 2: return "Keystrokes: " + onOff(Settings.keystrokes);
            case 3: return "Own nametag: " + onOff(Settings.ownNametag);
            default: return "";
        }
    }

    @Override
    public void initGui() {
        buttonList.clear();
        int top = height / 4;
        for (int i = 0; i < 4; i++) {
            buttonList.add(new GuiButton(i, width / 2 - 100, top + i * 24, 200, 20, label(i)));
        }
        buttonList.add(new GuiButton(4, width / 2 - 100, top + 4 * 24 + 8, 200, 20, "Apply FPS boost settings"));
        buttonList.add(new GuiButton(5, width / 2 - 100, top + 5 * 24 + 8, 200, 20, "Done"));
    }

    @Override
    protected void actionPerformed(GuiButton b) throws IOException {
        switch (b.id) {
            case 0: Settings.showFps = !Settings.showFps; break;
            case 1: Settings.showCps = !Settings.showCps; break;
            case 2: Settings.keystrokes = !Settings.keystrokes; break;
            case 3: Settings.ownNametag = !Settings.ownNametag; break;
            case 4: BoostTweaks.apply(); b.displayString = "FPS boost applied"; return;
            case 5: Settings.save(); mc.displayGuiScreen(null); return;
        }
        b.displayString = label(b.id);
        Settings.save();
    }

    @Override
    public void drawScreen(int mx, int my, float pt) {
        drawDefaultBackground();
        drawCenteredString(fontRendererObj, "Abdo Client", width / 2, height / 4 - 20, 0xFFFFFF);
        super.drawScreen(mx, my, pt);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }
}
