package com.fpsclient;

import java.io.File;

import net.minecraftforge.common.config.Configuration;

public class Settings {
    public static boolean showFps = true;
    public static boolean showCps = true;
    public static boolean keystrokes = true;
    public static boolean ownNametag = true;

    private static Configuration cfg;

    public static void load(File file) {
        cfg = new Configuration(file);
        showFps = cfg.get("hud", "showFps", true).getBoolean();
        showCps = cfg.get("hud", "showCps", true).getBoolean();
        keystrokes = cfg.get("hud", "keystrokes", true).getBoolean();
        ownNametag = cfg.get("hud", "ownNametag", true).getBoolean();
        cfg.save();
    }

    public static void save() {
        if (cfg == null) return;
        cfg.get("hud", "showFps", true).set(showFps);
        cfg.get("hud", "showCps", true).set(showCps);
        cfg.get("hud", "keystrokes", true).set(keystrokes);
        cfg.get("hud", "ownNametag", true).set(ownNametag);
        cfg.save();
    }
}
