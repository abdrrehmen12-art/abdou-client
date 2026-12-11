package com.fpsclient;

import java.util.ArrayDeque;
import java.util.Deque;

import org.lwjgl.input.Mouse;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.FontRenderer;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.settings.GameSettings;
import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.client.event.MouseEvent;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

/** FPS / CPS counters and the keystrokes display. */
public class Hud {
    private final Deque<Long> leftClicks = new ArrayDeque<Long>();
    private final Deque<Long> rightClicks = new ArrayDeque<Long>();

    private static int cps(Deque<Long> clicks) {
        long now = System.currentTimeMillis();
        while (!clicks.isEmpty() && now - clicks.peekFirst() > 1000L) clicks.pollFirst();
        return clicks.size();
    }

    @SubscribeEvent
    public void onMouse(MouseEvent e) {
        if (!e.buttonstate) return;
        long now = System.currentTimeMillis();
        if (e.button == 0) leftClicks.addLast(now);
        else if (e.button == 1) rightClicks.addLast(now);
    }

    @SubscribeEvent
    public void onRender(RenderGameOverlayEvent.Post e) {
        if (e.type != RenderGameOverlayEvent.ElementType.ALL) return;
        Minecraft mc = Minecraft.getMinecraft();
        if (mc.gameSettings.showDebugInfo) return;

        FontRenderer fr = mc.fontRendererObj;
        int x = 4, y = 4;
        int l = cps(leftClicks), r = cps(rightClicks);

        if (Settings.showFps) {
            fr.drawStringWithShadow("FPS: " + Minecraft.getDebugFPS(), x, y, 0xFFFFFF);
            y += 11;
        }
        if (Settings.showCps) {
            fr.drawStringWithShadow("CPS: " + l + " | " + r, x, y, 0xFFFFFF);
            y += 11;
        }
        if (Settings.keystrokes) {
            drawKeystrokes(mc, fr, x, y + 4, l, r);
        }
    }

    private void drawKeystrokes(Minecraft mc, FontRenderer fr, int x, int y, int l, int r) {
        GameSettings gs = mc.gameSettings;
        final int s = 22, gap = 2;

        key(fr, x + s + gap, y, s, s, "W", down(gs.keyBindForward));
        key(fr, x, y + s + gap, s, s, "A", down(gs.keyBindLeft));
        key(fr, x + s + gap, y + s + gap, s, s, "S", down(gs.keyBindBack));
        key(fr, x + 2 * (s + gap), y + s + gap, s, s, "D", down(gs.keyBindRight));

        int my = y + 2 * (s + gap);
        int bw = (3 * s + 2 * gap - gap) / 2;
        mouseKey(fr, x, my, bw, 26, "LMB", l, Mouse.isButtonDown(0));
        mouseKey(fr, x + bw + gap, my, bw, 26, "RMB", r, Mouse.isButtonDown(1));

        // space bar
        key(fr, x, my + 26 + gap, 3 * s + 2 * gap, 12, "", down(gs.keyBindJump));
        Gui.drawRect(x + 14, my + 26 + gap + 5, x + 3 * s + 2 * gap - 14, my + 26 + gap + 7,
                down(gs.keyBindJump) ? 0xFF000000 : 0xFFFFFFFF);
    }

    private static boolean down(KeyBinding kb) {
        return kb.isKeyDown();
    }

    private void key(FontRenderer fr, int x, int y, int w, int h, String label, boolean pressed) {
        Gui.drawRect(x, y, x + w, y + h, pressed ? 0x99FFFFFF : 0x66000000);
        if (!label.isEmpty()) {
            fr.drawString(label, x + (w - fr.getStringWidth(label)) / 2, y + (h - 8) / 2,
                    pressed ? 0x000000 : 0xFFFFFF);
        }
    }

    private void mouseKey(FontRenderer fr, int x, int y, int w, int h, String label, int cps, boolean pressed) {
        Gui.drawRect(x, y, x + w, y + h, pressed ? 0x99FFFFFF : 0x66000000);
        int main = pressed ? 0x000000 : 0xFFFFFF;
        int sub = pressed ? 0x444444 : 0xAAAAAA;
        fr.drawString(label, x + (w - fr.getStringWidth(label)) / 2, y + 4, main);
        String c = cps + " CPS";
        fr.drawString(c, x + (w - fr.getStringWidth(c)) / 2, y + 15, sub);
    }
}
