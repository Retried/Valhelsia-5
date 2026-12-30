# Dryguy Essentials

Unofficial fixes for modded Minecraft 1.19.2 on Forge, collected in one mod. Each fix turns on only when the mod it is made for is installed. **Install the same version on the client and on the server.**

## Worlds

- **Worlds from older mod versions.** Worlds made with older versions of Atmospheric, Environmental, Every Compat, Create, Iron's Spells and a few other mods keep their biome layout, blocks, items and block contents. Install this mod *before* you open the old world for the first time, and keep it installed. Needs Blueprint 6.2.0 and TerraBlender 2.0.1.166.
- **Every Compat 2.5.32 and newer.** Brings back Valhelsia Structures posts and Twilight Forest mangrove leaf blocks, and adds recipes and models that some of its items miss.
- **Simple Backups 2.1.15.** Writes all changed chunks to disk before a backup, also with Smooth Chunk Save. A backup that is still running no longer keeps the closed world in memory, so opening a world again does not run out of memory.
- **Chunk Sending 2.8.** After a teleport to another dimension, players no longer get waiting chunks of the dimension they left.

## Stability and memory

- Closed worlds and reloaded models no longer stay in memory (Citadel, Alex's Mobs, Tetra, Eureka and others). Create 0.5.1 trains no longer collect useless data.
- Reopening a world with Applied Energistics 2 no longer hangs on the loading screen.
- **ModernFix 5.28.3.** Structures that mods made for older versions of the game are converted in the background after the first world load. Before, the world froze for 1 to 2 seconds each time such a structure generated.
- FancyMenu no longer crashes on buttons that are 0 or 1 pixel wide.
- Client and server number the entity data added by mods in the same order, which stops "Invalid entity data item type" errors.

- **Effortless Building 3.5.** Build modes no longer crash with blocks that need a player to be placed, such as Twilight Forest's spiral bricks.
- **Mekanism 10.3.9.** Cables, pipes and tubes that have no network yet no longer crash the game while they are drawn, for example on Valkyrien Skies ships. Multiblocks save a changed ID right away.
- **Mekanism 10.3.9 with Inventory HUD+ 3.4.26.** Night vision from the Vision Enhancement Unit of the MekaSuit helmet is no longer listed on the screen and in the inventory. Night vision from potions and all other effects still are.
- **FerriteCore 5.0.3.** Changes from newer versions: less memory for models and block states, faster model loading, and a proper error when a mod sets a block property to a wrong value.
- **Atmospheric 5.1.2.** Saving the world while a flowering dragon fruit rolls no longer crashes the game.
- **Create: Connected 0.9.4 with Copycats+.** Placing the Create: Connected Copycat Fence Gate no longer crashes the game.
- **ME Requester 1.1.4.** Requests with missing ingredients wait up to 30 seconds between tries instead of planning all the time, and no longer mix up their plans.

## Gameplay

- **Twilight Forest 4.2.1518.** Uncrafting table fixes (duplication, lost ingredients), plus the newer Naga fight and one shared boss bar for the Knight Phantoms.
- **PneumaticCraft 1.19.2-4.3.15.** Fixes duplication of drones, the Solar Compressor and fluids.
- **AE2WTLib 12.9.7.** Restocking no longer gives drinks and stews back after use.
- **Farmer's Delight 1.2.4.** A meal taken out of the Cooking Pot with a bowl stays taken after the world is loaded again.
- **Immersive Aircraft 0.7.11.** Arrows shot by the Heavy Crossbow cannot be picked up, because one arrow gives two shots.
- **FramedBlocks 6.8.6.** A blueprint with two equal camos takes 2 items instead of 64.
- **Ensorcellation 4.3.1.** Soulbound items wait for the respawn outside the inventory of the dead player.
- **Create 0.5.1.i.** On a contraption, a Toolbox no longer crashes the server after a restart when Smarter Contraption Storage is installed, a Quark Crate keeps its items after a restart, and items no longer vanish in a Tetra workbench or a PneumaticCraft Programmable Controller.
- **Create Utilities 0.3.0.** Taking apart a contraption on a chest minecart no longer deletes the items in the minecart. Items moved into a Void Chest with shift-click are saved.
- **Smarter Contraption Storage 1.3.2.** Items collected into empty Storage Drawers stay after the contraption is taken apart, compacting drawers keep their full capacity, and the Sophisticated Backpacks magnet no longer duplicates items. Keep `AutoDumping = false` in the config of that mod: it can delete fluids and empty buckets, and this fix does not cover it.
- **Create: Dreams n' Desires 1.2c.** Players can break blocks on a dedicated server again, a Giant Gear on a chunk border no longer freezes world loading, and a Brass Gearbox no longer crashes the client. Also fixes the Modular Drill heads and its missing model, the Excavation Drill, Deforester Saw, Block Zapper, Jetpack and Item Stockpile.
- **Create 0.5.1.** The Mechanical Harvester picks Brewberries (Blue Skies), Mulberries (Upgrade Aquatic), Azure Berries (Enlightened End), Tall Aloe Vera (Atmospheric), Vanilla (Neapolitan) and Aether berry bushes. It used to skip or uproot them. The plants stay and grow again.
- **Create Hypertube 0.6.0 with Valkyrien Skies 2.4.x.** Tubes work on rotated and moving ships: the ride, the camera and the exit follow the ship, and so do accelerators and detectors.
- **Valkyrien Skies 2.4.12.** Removing a ship with two or more disabled collision pairs, such as a vehicle with Trackwork sprockets, no longer kills the physics thread and freezes the world.
- **Open Parties and Claims 0.34.x.** Spawner farms in forceloaded chunks work while nobody is near, and forceloads work right after a server restart. Spawners stop at 100 of their mobs in any 3x3 chunks.
- **Open Parties and Claims 0.34.x.** Witches and illagers from spawners no longer get stuck at chunk borders inside a claim that does not allow village raids. Raids and mobs from outside are still kept out.
- **Open Parties and Claims 0.34.x with Valkyrien Skies 2.4.12.** A ship over a claim is protected like the claim: strangers cannot break it, open its chests or blow it up. Helms and seats still work with an empty hand, so a pilot is never stuck.
- **Open Parties and Claims 0.34.x with Create Big Cannons 5.6.0.** Shells, autocannons, shrapnel and fluid shells no longer break blocks in claims that do not allow explosions. Shells have no owner, so this includes your own claim.
- **Valkyrien Skies 2.4.12.** Menus of Engineer's Decor, Immersive Petroleum machines and the Create Big Cannons ammo container stay open on ships.
- **VMod 1.9.1.** The Toolgun only works in creative mode, also for operators. For creative players who are not operators, the Toolgun respects Open Parties and Claims, joins points up to 64 blocks apart, moves ships up to 32 blocks in snap mode and has to be in the main hand. Which modes are allowed is still up to VMod's own roles.
- **Create Big Cannons 5.6.0 with Valkyrien Skies 2.4.12.** Firing a cannon on a ship no longer stops the ship.
- **More Minecarts 1.5.7.** Using a Holo Remote at the height limit shows a message instead of causing an error.
- **Estrogen 4.1.1.** Giving its effect to a mob no longer causes an error. The effect does nothing to mobs.
- **Quark 3.4-418.** Pistons no longer push blocks from the tag `dryguy_essentials:not_pushed_by_pistons`, such as parts of multiblocks, ship helms and colony huts. Chests can still be pushed.
- **Windswept 2.2.3 with Neapolitan 4.1.0.** Wooden buckets work with milk in cauldrons.
- **Ad Astra 1.12.7 and newer 1.12.x.** Space stations always have air and a safe temperature. Planets are unchanged.

## Client

- ModernFix 5.28.3: with `mixin.perf.dynamic_resources=true`, connected and glowing textures (Connectedness 2.0.1a), elevator arrows (ElevatorID), rotated AE2 machines, Twilight Forest leaves, Aether berry bushes, the Ghostly Pickaxe (Alex's Mobs) and snowy plants (Snow! Real Magic! 6.5.4) look the same as without that option.
- Just Enough Resources shows villager trades that it used to skip.
- Immersive Engineering machines appear in EMI and JEI on servers.
- Nitrogen 1.0.7 (a library inside The Aether): fluid tooltips work with JEI 11.81 and newer.
- Rechiseled 1.3.0: EMI has a readable chiseling page with all variants of a block.
- Jade Addons 3.6.0: looking at a placed Copper Backtank shows its air again.
- Malum 1.5.0.4 with Lodestone 1.4.2.90: the Soul Ward bar no longer crashes the game and Malum items show their particles in menus.
- Malum 1.5.0.4: Runewood and Soulwood signs no longer crash the game.
- Embeddium 0.3.44 with asynchronous occlusion culling: a long teleport no longer crashes the game while it draws chests or machines of unloaded chunks.
- Xaero's World Map 1.47.0: leaving a world no longer closes the jar of a random mod, which crashed the next resource reload. Open Parties and Claims 0.34.x wakes its file thread without the same risk.
- Trackwork 1.2.4.1 (backport): tracks are drawn as soon as the vehicle is assembled.
- Vivid Colors: more vivid world colors without shaders. With Embeddium 0.3.43 or newer there is a slider in Video Settings, Quality. Without it, change `vividColorsStrength` in `config/dryguy_essentials-client.toml`. 0 turns it off.

## Good to know

If one of these mods is installed in a version that its fix does not know, the game stops at startup and names the version it expects.

This mod is not affiliated with the authors of the mods above. It contains no files from them, except for changes ported from newer versions of Twilight Forest by TeamTwilight (LGPL-2.1), FerriteCore by malte0811 with an idea by KJP12 (MIT) and Mekanism (MIT). Source code and license: https://github.com/Retried/Youngwilcy-ModPack/tree/main/addons/dryguy-essentials
