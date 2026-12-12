package com.fpsclient;

import java.io.File;

import org.lwjgl.input.Keyboard;

import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.client.ClientCommandHandler;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.FMLCommonHandler;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.Mod.EventHandler;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;

@Mod(modid = FpsClientMod.MODID, name = "Abdo Client", version = "1.0",
        clientSideOnly = true, acceptedMinecraftVersions = "[1.8.9]")
public class FpsClientMod {
    public static final String MODID = "fpsclient";

    public static KeyBinding keyEmotes;
    public static KeyBinding keySettings;
    public static KeyBinding keyToggleSprint;

    @EventHandler
    public void init(FMLInitializationEvent event) {
        Minecraft mc = Minecraft.getMinecraft();
        Settings.load(new File(mc.mcDataDir, "config/fpsclient.cfg"));

        keyEmotes = new KeyBinding("Emote menu", Keyboard.KEY_B, "Abdo Client");
        keySettings = new KeyBinding("Client settings", Keyboard.KEY_RSHIFT, "Abdo Client");
        keyToggleSprint = new KeyBinding("Toggle sprint", Keyboard.KEY_NONE, "Abdo Client");
        ClientRegistry.registerKeyBinding(keyToggleSprint);
        ClientRegistry.registerKeyBinding(keyEmotes);
        ClientRegistry.registerKeyBinding(keySettings);

        MinecraftForge.EVENT_BUS.register(new Hud());
        MinecraftForge.EVENT_BUS.register(new Emotes());
        MinecraftForge.EVENT_BUS.register(new Nametag());
        NoHurtCam noHurt = new NoHurtCam();
        MinecraftForge.EVENT_BUS.register(noHurt);
        FMLCommonHandler.instance().bus().register(noHurt);
        MinecraftForge.EVENT_BUS.register(new MenuHooks());
        MinecraftForge.EVENT_BUS.register(new OldAnimations());
        MobileSupport mobile = new MobileSupport();
        MinecraftForge.EVENT_BUS.register(mobile);
        ClientCommandHandler.instance.registerCommand(mobile);
        FMLCommonHandler.instance().bus().register(this);
    }

    @SubscribeEvent
    public void onTick(TickEvent.ClientTickEvent e) {
        Minecraft mc = Minecraft.getMinecraft();

        if (e.phase == TickEvent.Phase.START) {
            // toggle sprint: hold the vanilla sprint key down for the player
            if (Settings.toggleSprint && mc.thePlayer != null && mc.currentScreen == null) {
                KeyBinding.setKeyBindState(mc.gameSettings.keyBindSprint.getKeyCode(), true);
            }
            return;
        }

        Emotes.tick();
        MobileSupport.tick();

        if (keyToggleSprint.isPressed()) {
            Settings.toggleSprint = !Settings.toggleSprint;
            Settings.save();
            if (!Settings.toggleSprint) {
                KeyBinding.setKeyBindState(mc.gameSettings.keyBindSprint.getKeyCode(), false);
            }
        }

        if (mc.currentScreen != null) return;
        if (keySettings.isPressed()) {
            mc.displayGuiScreen(new SettingsGui());
        } else if (keyEmotes.isPressed() && mc.theWorld != null) {
            mc.displayGuiScreen(new EmoteGui());
        }
    }
}
