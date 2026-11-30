# The Thing (Fabric, Minecraft 26.3)

A Fabric mod inspired by John Carpenter's *The Thing* (1982): creatures that secretly imitate the people and animals around you, and that grow whatever body parts the moment calls for.

This is a fresh rebuild for Minecraft 26.3. It started as a fork of FakeACat's [From Another World](https://github.com/FakeACat/FromAnotherWorld-Architectury), shared with permission to fork. Thanks to FakeACat for the original mod.

## Getting the mod

Every push builds the mod on GitHub. Open the **Actions** tab, pick the latest green run, and download **Artifacts**. Inside is `thething-<version>.jar`.

Install it with Fabric Loader 0.20.1 or newer, Fabric API, and AzureLib 4.1.11 or newer (both on Modrinth).

## Folders

- `src/` the mod itself.
- `art/` art workspace: placeholders, the original mod's models and textures, and a guide for Blockbench. Start with `art/README.md`.
- `legacy/` the original 1.20.1 code, kept for reference only. It isn't built.

## Status

Early. Right now there's one placeholder Thing mob (spawn egg in the Spawn Eggs tab). Assimilation and the dynamic burst-out system are next.
