# Totally Legit — Client Edition

A Fabric **client-side** menu for Minecraft 1.21.11.

## Open the menu
Press **G** in-game. Press Escape or click Close to exit.

## Build with GitHub Actions (no local Gradle install)
1. Upload the entire project to a GitHub repository.
2. Open the **Actions** tab.
3. Run **Build Totally Legit Client Mod**.
4. Download the `totally-legit-client` artifact from the completed workflow run.
5. Put `totally-legit-2.0.0.jar` in your Minecraft client's `.minecraft/mods` folder.

## Requirements
- Minecraft Java Edition 1.21.11
- Fabric Loader
- Fabric API
- Java 21 runtime

## Scope
This is a client-side UI starter with working page navigation and the G key toggle.
The feature pages are previews, not the complete original server-side feature set. No real
money transfer, player-item consumption, random prize draw, or destructive inventory action
is implemented.
