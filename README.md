# MEGALOPHOBIA: THE UNKNOWN

A Minecraft horror mod for **Minecraft 1.20.1**, **Forge 47.2.0 or a compatible 47.4.x build**, **Java 17**, and **GeckoLib 4.4.9 (Forge)**.

## Install

1. In the Minecraft Launcher, create or select a **Forge 1.20.1 / Forge 47.2.0** installation. Do not use Vanilla, Fabric, or NeoForge.
2. Install **GeckoLib 4.4.9 for Forge 1.20.1** as a separate mod. GeckoLib is a required library and is not bundled inside this mod JAR.
3. Open the latest successful **Build Megalophobia** run in the repository's Actions tab. Download the **Megalophobia-1.0.2** artifact and extract the ZIP.
4. Copy `MegalophobiaTheUnknown-1.0.2.jar` from the extracted archive into the `mods` folder of the exact Minecraft instance you launch. Do not put the outer ZIP in `mods`.
5. Remove older `MegalophobiaTheUnknown-*.jar` files from that same folder so only one version of this mod is installed.
6. Launch the Forge profile. On the main menu, open **Mods** and confirm that **Megalophobia: The Unknown** appears.

After entering a world, the mod displays a confirmation message. Its items and creature spawn eggs are in the **Megalophobia: The Unknown** Creative tab. A starter kit is given once to each player.

## Build

The GitHub Actions workflow runs a clean Gradle build and verifies that the output JAR contains the mod metadata, Java entry point, language files, generated textures, and biome spawn data.

Build locally with:

```bash
gradle --no-daemon clean build
```
