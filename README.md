# Abdo Client (Forge 1.8.9)

Features
- FPS counter and CPS counter (left | right) top-left
- Keystrokes display: WASD, LMB/RMB with per-button CPS, space bar
- Your own nametag above your head in third person
- Emote menu (default key **B**): Party Dance, Wave, Spin, Cheer. Moving or jumping cancels. Client-side only, other players can't see them.
- Settings screen (default key **Right Shift**): toggle each HUD element, and a one-click "Apply FPS boost settings" (fast graphics, minimal particles, no AO, no vsync, unlimited FPS, render distance capped at 6)

Keys can be changed in Options > Controls > Abdo Client.

## Build
Needs JDK 8 and Gradle 2.14 (ForgeGradle 2.1 doesn't work on newer Gradle/Java).

    gradle setupDecompWorkspace
    gradle build          # jar in build/libs/
    gradle runClient      # test in dev

Drop the jar in `.minecraft/mods` of a Forge 1.8.9 (11.15.1.2318) profile.

## Extra FPS: JVM args for your launcher
    -Xmx3G -Xms3G -XX:+UseG1GC -XX:MaxGCPauseMillis=50 -XX:+UnlockExperimentalVMOptions -XX:G1NewSizePercent=30

## PojavLauncher (Android / iOS)
1. In PojavLauncher, install **Forge 1.8.9** (Create profile > version 1.8.9 > Install Forge, or use the Forge installer jar via "Install game with Forge/Optifine"). Use Java 8 runtime for this profile.
2. Copy `AbdoClient-1.0.jar` into the profile's `mods` folder (Pojav: `/storage/emulated/0/games/PojavLauncher/.minecraft/mods`, or `<game dir>/mods` for a custom game directory).
3. Launch the Forge profile. "Abdo Client" shows in the Mods list.

No keyboard needed:
- **Pause menu**: tap "Abdo Client" (settings) or "Emotes" at the top-left.
- **Chat**: type `/abdo` for settings or `/abdo emotes` for the emote menu.
- Or map a Pojav on-screen control button to key **B** (emotes) or **Right Shift** (settings).

Tips: lower render distance and use "Apply FPS boost settings"; in Pojav settings try a lower resolution scale and a smaller allocated RAM if the game crashes.

## Build without installing anything (GitHub Actions)
Create a free GitHub repo, upload the contents of this folder (including the hidden `.github` folder), open the **Actions** tab, run "Build Abdo Client jar", then download the `AbdoClient-jar` artifact. It contains `AbdoClient-1.0.jar`.
