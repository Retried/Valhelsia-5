# Dryguy Essentials

Unofficial fixes for modded Minecraft 1.19.2 on Forge, collected in one mod. Each fix turns on only when the mod it is made for is installed. **Install the same version on the client and on the server.**

## Worlds

- **Worlds from older mod versions.** Worlds made with older versions of Atmospheric, Environmental, Every Compat, Create, Iron's Spells and a few other mods keep their biome layout, blocks, items and block contents. Install this mod *before* you open the old world for the first time, and keep it installed. Needs Blueprint 6.2.0 and TerraBlender 2.0.1.166.
- **Every Compat 2.5.32 and newer.** Brings back Valhelsia Structures posts and Twilight Forest mangrove leaf blocks.
- **Simple Backups 2.1.15.** Writes all changed chunks to disk before a backup, also with Smooth Chunk Save.

## Stability and memory

- Closed worlds and reloaded models no longer stay in memory (Citadel, Alex's Mobs, Tetra, Eureka and others). Create 0.5.1 trains no longer collect useless data.
- Reopening a world with Applied Energistics 2 no longer hangs on the loading screen.
- FancyMenu no longer crashes on buttons that are 0 or 1 pixel wide.
- Client and server number the entity data added by mods in the same order, which stops "Invalid entity data item type" errors.

## Gameplay

- **Twilight Forest 4.2.1518.** Uncrafting table fixes (duplication, lost ingredients), plus the newer Naga fight and one shared boss bar for the Knight Phantoms.
- **Open Parties and Claims 0.34.x.** Spawner farms in forceloaded chunks work while nobody is near, and forceloads work right after a server restart. Spawners stop at 100 of their mobs in any 3x3 chunks.
- **Ad Astra 1.12.7 and newer 1.12.x.** Space stations always have air and a safe temperature. Planets are unchanged.

## Client

- Just Enough Resources shows villager trades that it used to skip.
- Immersive Engineering machines appear in EMI and JEI on servers.
- Vivid Colors: more vivid world colors without shaders. With Embeddium 0.3.43 or newer there is a slider in Video Settings, Quality. Without it, change `vividColorsStrength` in `config/dryguy_essentials-client.toml`. 0 turns it off.

## Good to know

If one of these mods is installed in a version that its fix does not know, the game stops at startup and names the version it expects.

This mod is not affiliated with the authors of the mods above. It contains no files from them, except for changes ported from newer versions of Twilight Forest by TeamTwilight, under LGPL-2.1. Source code and license: https://github.com/Retried/Youngwilcy-ModPack/tree/main/addons/dryguy-essentials
