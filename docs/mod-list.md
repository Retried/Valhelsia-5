# Mod list

**English** | [Polski](mod-list.pl.md)

The list is stored in the [packwiz](https://packwiz.infra.link/) format. Each mod has one file, `mods/<name>.pw.toml`, with its exact version, checksum and file number on CurseForge or Modrinth. The repository contains one jar file, our own mod Dryguy Essentials.

- `pack.toml`: pack name and version, Minecraft 1.19.2, Forge 43.5.2.
- `mods/`: 373 mods (nine of them server-only). Twenty-four are our own builds, downloaded from GitHub releases. The rest come from CurseForge and Modrinth.
- `resourcepacks/`: three resource packs by xali, all of which were already in the original Valhelsia 5.
- `resourcepacks/Old Sounds.zip`: old damage, explosion and door sounds from [Vanilla Tweaks](https://vanillatweaks.net/). It is off by default. Players turn it on in Options, Resource Packs.
- `config/openloader/resources/`: resource packs that are always on, also in instances that already have their own `options.txt`. Vanilla Details is a selection of eight Vanilla Tweaks. Chibi Spirits is downloaded from [CurseForge](https://www.curseforge.com/minecraft/texture-packs/chibi-spirits), because its license does not allow copying it into this repository. The CurseForge app puts it in `resourcepacks/`, so it is also turned on in `config/defaultoptions/options.txt`.
- `index.toml`: an index of every file in the pack. packwiz generates it, so do not edit it by hand.

## Our own builds

These are mods that were ported to Forge 1.19.2 or fixed, under the GPL, LGPL, MIT and Apache licenses. They may be shared together with the license and author credits, and for GPL and LGPL also with the source code of that exact version.

On the list, downloaded from GitHub releases:

| Mod | License | Side | Release |
|---|---|---|---|
| Applied Energistics 2 12.10.0 | LGPL-3.0, textures and models CC BY-NC-SA 3.0 | client and server | [forge/v12.10.0](https://github.com/Retried/Applied-Energistics-2/releases/tag/forge/v12.10.0) |
| BlueMap 5.31-25 | MIT | server | [bluemap-5.31-25](https://github.com/Retried/BlueMap/releases/tag/bluemap-5.31-25) |
| Carry On 2.1.6 | LGPL-3.0 | client and server | [v2.1.6-1.19.2](https://github.com/Retried/CarryOn/releases/tag/v2.1.6-1.19.2) |
| Chunky 1.5.122 | GPL-3.0 | client and server | [1.5.122-forge-1.19.2](https://github.com/Retried/Chunky/releases/tag/1.5.122-forge-1.19.2) |
| Create Ore Excavation 1.5.3 | MIT | client and server | [1.19.2-1.5.3](https://github.com/Retried/Create-Ore-Excavation/releases/tag/1.19.2-1.5.3) |
| Create Hypertube 0.6.0 | Apache-2.0 | client and server | [1.19.2-0.6.0](https://github.com/Retried/CreateHypertubes/releases/tag/1.19.2-0.6.0) |
| Create: Sound of Steam 0.5.2 | MIT | client and server | [1.19.2-0.5.2](https://github.com/Retried/SoundOfSteam/releases/tag/1.19.2-0.5.2) |
| Embeddium 0.3.44 | LGPL-3.0 | client | [0.3.44-mc1.19.2](https://github.com/Retried/embeddium/releases/tag/0.3.44-mc1.19.2) |
| EMI 1.1.27 | MIT | client and server | [1.1.27+1.19.2](https://github.com/Retried/emi/releases/tag/1.1.27%2B1.19.2) |
| Eureka 1.7.0 | Apache-2.0 | client and server | [1.19.2-1.7.0+8709cf13a7](https://github.com/Retried/Eureka/releases/tag/1.19.2-1.7.0%2B8709cf13a7) |
| FastSuite 7.0.0 | MIT | client and server | [7.0.0-mc1.19.2](https://github.com/Retried/FastSuite/releases/tag/7.0.0-mc1.19.2) |
| FramedBlocks BlueMap Compat 2.0.2 | MIT | server | [v2.0.2-build.8](https://github.com/Retried/fb-bluemap-compat/releases/tag/v2.0.2-build.8) |
| Galospheric Delight 6.42.2 | MIT | client and server | [1.19.2-6.42.2](https://github.com/Retried/Galospheric-Delight/releases/tag/1.19.2-6.42.2) |
| ImmediatelyFast 1.4.1 | LGPL-3.0 | client | [v1.4.1](https://github.com/Retried/ImmediatelyFast/releases/tag/v1.4.1) |
| ModernFix 5.28.3 | LGPL-3.0 | client and server | [5.28.3+mc1.19.2](https://github.com/Retried/ModernFix/releases/tag/5.28.3%2Bmc1.19.2) |
| Nvidium 0.3.1-forge.4 | LGPL-3.0 | client | [0.3.1-forge.4-mc1.19.2](https://github.com/Retried/nvidium/releases/tag/0.3.1-forge.4-mc1.19.2) |
| Sodium Dynamic Lights 2.0.3 | MIT | client | [2.0.3-mc1.19.2](https://github.com/Retried/SodiumDynamicLights/releases/tag/2.0.3-mc1.19.2) |
| Sodium Extras 2.1.2 | LGPL-3.0 | client | [2.1.2-mc1.19.2](https://github.com/Retried/SodiumExtras/releases/tag/2.1.2-mc1.19.2) |
| spark 1.10.208 | GPL-3.0 | client and server | [forge-1.19.2-v1.10.208](https://github.com/Retried/spark/releases/tag/forge-1.19.2-v1.10.208) |
| Swiftboot 0.5.39 | LGPL-3.0 | client | [0.5.39-forge.1.19.2](https://github.com/Retried/swiftboot/releases/tag/0.5.39-forge.1.19.2) |
| Trackwork 1.2.4.1 | MIT, some assets CC BY 4.0 | client and server | [1.19.2-1.2.4.1](https://github.com/Retried/trackwork/releases/tag/1.19.2-1.2.4.1) |
| Valkyrien Sails 0.3.2 | LGPL-3.0 (`LICENSE` file; the mod metadata says MIT) | client and server | [1.19.2-0.3.2+f4670d9abb](https://github.com/Retried/valkyrien-sails/releases/tag/1.19.2-0.3.2%2Bf4670d9abb) |
| Valkyrien Skies 2 2.4.12 | LGPL-3.0 | client and server | [1.19.2-2.4.12+fd9c4e70c0](https://github.com/Retried/Valkyrien-Skies-2/releases/tag/1.19.2-2.4.12%2Bfd9c4e70c0) |
| VMod 1.9.1 | MIT | client and server | [1.19.2-1.9.1+a6c0f78439](https://github.com/Retried/VMod/releases/tag/1.19.2-1.9.1%2Ba6c0f78439) |
| VS Hose Connectors 0.2.4 | MIT | client and server | [1.19.2-0.2.4](https://github.com/Retried/VS_Hose_Connectors/releases/tag/1.19.2-0.2.4) |

AE2, Carry On, Create Hypertube, Create Ore Excavation, Create: Sound of Steam, FastSuite, ModernFix, Valkyrien Skies 2 and its add-ons (Eureka, Valkyrien Sails, VMod, VS Hose Connectors) must be the same version for players and on the server. AE2, FastSuite and Valkyrien Skies 2 also require Forge 43.5.2 or newer.

Do not replace a file in an existing release. The list contains its checksum, so installation would stop working. A new build means a new release and an updated entry in `mods/`.

## Valkyrien Skies 2

This is a backport of version 2.4 from 1.20.1. Valkyrien Skies add-ons released for 1.19.2 were made for the old 2.1.2, and most of them refer to code that no longer exists in 2.4. This includes the official 1.19.2 release of Eureka, Clockwork, CC: VS, KubeVS and Create: Interactive. Do not add them, even though the launcher will not report a missing dependency.

The mod's release does not contain its physics engine (vs-core and Krunch), because the engine is closed and has no license that lets us share it. The entries in `valkyrienskies-engine/` download its six files from the [server of the authors](https://maven.valkyrienskies.org). At startup the mod joins them with its own code and saves the result in `valkyrienskies-engine/cache`. If a file is missing or damaged, the game or server does not start and shows its name.

- **Do not give anyone these six files or the `cache` folder.** Do not add them to a zip or to this repository. `.gitignore` skips them.
- Prism instances with automatic updates and `server/update` download the engine by themselves.
- `tools/export-client.py` leaves the engine out of the zip. Whoever installs that zip has to download the files listed in `valkyrienskies-engine/POBIERZ-DOWNLOAD.txt`. `packwiz curseforge export` on its own would put the engine in the zip.
- When you change the version of the mod, compare the six entries with `META-INF/valkyrienskies/engine.txt` in the new jar.

Eureka, Valkyrien Sails and VMod on the list are separate backports from 1.20.1, built for Valkyrien Skies 2.4.12. Eureka and VMod do not accept version 2.4.13 or newer, so they have to be rebuilt for such an update. VMod has no recipes of its own. The Toolgun only works in creative mode ([Dryguy Essentials](../addons/dryguy-essentials/docs/vmodsurvival.md), page in Polish). In survival, VS Hose Connectors join ships.

The exception is Jade VS 1.0.0 from Modrinth, which has been tested with this backport on both client and server. Without it, when you look at blocks on a ship, Jade shows the contents of the block you looked at before.

## Create Ore Excavation

This is a backport of version 1.5.3 from 1.20.1. Veins already saved in a world by 1.2.3 are kept. Chunks that have not been checked yet use the new generator, which places veins much less often.

In this version veins are separate from the drilling recipes, so KubeJS scripts and data packs written for 1.2.x will not work. The new format is described in the [mod's README](https://github.com/Retried/Create-Ore-Excavation/tree/1.19.2-1.5.3#kubejs).

## Mods downloaded from Modrinth

Design n' Decor, Dreams & Desires, EntityCulling and Not Enough Animations do not download automatically from CurseForge, because their authors turned that off. The same authors publish identical files on Modrinth, so the entries in `mods/` have two sources:

- `[download]`: the Modrinth address, used by packwiz-installer (the server and the self-updating instance),
- `[update.curseforge]`: the CurseForge file number, used by the `tools/export-client.py` export.

**Do not remove `[update.curseforge]`.** Without it the export would put the jar files in the zip, which the licenses of these mods do not allow. After changing a version with packwiz, enter the address again and check that the SHA-1 checksum is the same on both sites.

When you import the regular zip file, Prism still asks you to download these four mods from CurseForge by hand.

## EntityCulling

The list uses the official 1.6.1 release from CurseForge, the newest one for Forge 1.19.2. Our own 1.12.3 build must not be shared: the author allows the mod to be used in packs on CurseForge and Modrinth, but forbids putting the jar files anywhere else. The entry must keep the CurseForge file number, see [Mods downloaded from Modrinth](#mods-downloaded-from-modrinth).

## FancyMenu

The list uses the official FancyMenu 3.10.0 from CurseForge. A modified jar must not be given to anyone, so the crash fix is in our own mod, [Dryguy Essentials](../addons/dryguy-essentials/docs/fancymenu.md) (page in Polish). Without it the game may crash, for example when opening an AE2 Wireless Terminals terminal.

Do not update FancyMenu to 3.11.0–3.11.2, because those versions do not start on 1.19.2. The entry must point to CurseForge, not Modrinth. Otherwise exporting to the CurseForge format will bundle the jar file in the pack, which the license forbids.

Saturn (disabled in the instance) and Oculus are also not on the list. The pack does not support shaders, so it does not include any shader packs.

## Effortless Building

The list uses the official version 3.5, the last one for 1.19.2. On its own it crashes the game in building mode with some blocks, for example Spiral Bricks from Twilight Forest. [Dryguy Essentials](../addons/dryguy-essentials/docs/effortlessbuilding.md) (page in Polish) fixes that, so our separate 3.5.1 build is no longer needed.

## FerriteCore

The list uses the official version 5.0.3, the last one for 1.19.2. [Dryguy Essentials](../addons/dryguy-essentials/docs/ferritecore.md) (page in Polish) adds the changes from newer versions that used to be in our separate 5.0.4 build.

## EMI, JEI and Polymorph

EMI shows recipes in the game, and JEI provides it with data from mods that do not support EMI directly. EMI 1.1.27 is our own build, compatible with the new JEI API: when JEI is installed, it requires version 11.81.0 or newer. Polymorph 0.46.7 requires JEI 11.63 or newer.

Change these three mods together. The official EMI 1.1.24, the last one for 1.19.2, only works with an older JEI (tested with 11.16.0.1048 and Polymorph 0.46.6).

## Design n' Decor, Create Utilities and Smarter Contraption Storage

These are the newest versions for 1.19.2. None of them adds anything to world generation. Create Utilities and Smarter Contraption Storage need the [fixes in Dryguy Essentials](../addons/dryguy-essentials/docs/contraptionstorage.md) (in Polish), because items can be lost or duplicated without them.

Keep `AutoDumping` turned off in `config/Smarter_Contraption_Storage.toml`. When it is on, it can delete fluids and empty buckets.

The file downloads by itself, see [Mods downloaded from Modrinth](#mods-downloaded-from-modrinth).

## Dreams & Desires

Beta 1.2c, the last one for 1.19.2. It needs the [fixes in Dryguy Essentials](../addons/dryguy-essentials/docs/dreamsdesires.md) (in Polish): without them nobody can break any block on a server, and the world may not load at all.

The mod adds nothing to world generation. Every deposit has `frequency = 0.0` in `config/create_dd-common.toml`, because the `disableWorldGen` option alone does not work in this version. Do not delete that file.

The file downloads by itself, see [Mods downloaded from Modrinth](#mods-downloaded-from-modrinth).

## Create Hypertube

Glass tubes that move players and mobs quickly. This is our port of version 0.6.0 to 1.19.2. The mod adds nothing to world generation.

The tubes also work on Valkyrien Skies 2 ships, but on a rotated ship they need the [fix in Dryguy Essentials](../addons/dryguy-essentials/docs/hypertubeships.md) (in Polish).

## Trackwork

Wheels and tracks for Valkyrien Skies 2 vehicles, powered by Create. The author is Endalion; the [port of version 1.2.4.1 to 1.19.2](https://github.com/Retried/trackwork/tree/1.19.2-1.2.4.1) is ours. The mod adds nothing to world generation.

The code is under the MIT license. All rights to the author's current textures, models and sounds are reserved, so the port uses the ones from before 2025-12-05, which were free: MIT, and CC BY 4.0 for the files by Kipti. The horn and the shock absorber of the oleo wheels did not exist then, so the port has its own. The authors and licenses are listed in `assets/trackwork/LICENSE.txt` in the jar. **Do not copy assets from newer releases of Trackwork.**

Trackwork and Dryguy Essentials must be the same version for players and on the server.

## VS Hose Connectors

Connectors that move fluids, items, energy (FE) and Create rotation between Valkyrien Skies 2 ships, or between a ship and the ground. The author is M_K2525; the [port of version 0.2.4 to 1.19.2](https://github.com/Retried/VS_Hose_Connectors/tree/1.19.2-0.2.4) is ours. The mod adds nothing to world generation.

- Regular connectors are linked by hand, by clicking one and then the other. Magnet connectors link by themselves when they face each other within 5 blocks.
- A link breaks beyond 10 blocks. Regular connectors then have to be linked again. The distances are set in `serverconfig/vsfluidlink-server.toml` in the world folder.
- Connectors on one structure are unlinked when it is turned into a ship. Link them after assembling the ship.

## Create: Sound of Steam

Organ pipes for Create: seven stops in five sizes, powered by steam from a boiler or by air from a windchest and a fan. The author is FinchyMcFinch; the [port of version 0.5.1 to 1.19.2, with fixes,](https://github.com/Retried/SoundOfSteam/tree/1.19.2-0.5.2) is ours. The recordings come from Piotr Grabowski, who allowed the mod to use them. The mod adds nothing to world generation.

- Every pipe needs its own redstone signal. A pipe on a windchest only plays when the Windchest Controller is also powered and a fan blows towards it.
- Organs work on Valkyrien Skies 2 ships. Windchests that version 0.5.1 left facing the wrong way after a rotated ship was turned back into blocks have to be broken and placed again.
- The Piccolo is crafted with a mangrove log, because 1.19.2 has no cherry.

## Galospheric Delight

A Farmer's Delight add-on with dishes and tools based on Galosphere. It is made by Nub5s, Cucuber and Rofoo, and the [port of version 6.42 to 1.19.2](https://github.com/Retried/Galospheric-Delight/tree/1.19.2-6.42.2) is ours. It replaces Galosphere Delight, which had to be downloaded by hand. The mod adds nothing to world generation.

- Items and blocks from Galosphere Delight turn into their counterparts from this mod in an old world. Do not install both, because then nothing is converted.
- We added the silver, allurite and lumiere knives ourselves, so that the old knives have counterparts.
- Galosphere for 1.19.2 has no pink salt, so it is made from salt and pink dye. Phantom membrane replaces the cured membrane.

## Estrogen, Biomancy and Create: Broken Bad

The last versions for 1.19.2 (Estrogen 4.1.1, Biomancy 2.3.2.0, Broken Bad 2.4.1). None of these mods adds anything to world generation, so everything can be obtained in an old world too. Players and the server both need them.

- **Estrogen** for 1.19.2 has its Create part built in. The separate Create: Estrogen mod starts at 1.20.1, do not add it. Giving the effect to a mob would cause an error without the [fix from Dryguy Essentials](../addons/dryguy-essentials/docs/smallfixes.md).
- **Biomancy**: malignant flesh grows around a Primordial Cradle only after a sacrifice, and stops when the energy runs out. In a test one sacrifice reached about 14 blocks, the energy of 25 sacrifices about 55. It replaces dirt, sand, gravel, leaves and natural logs; planks, stone and chests stay. `primalEnergySupplyOfCradle = "NONE"` in `serverconfig/biomancy-server.toml` in the world folder limits it further (change it while the server is stopped).
- **Broken Bad**: Ephedra is bought from a farmer. A farmer whose trades are already set will not add it, so a new one is needed.

## Create Railways Navigator

The list uses beta 0.8.4, the newest one for 1.19.2. The required library, DragonLib 2.2.24, is built into the mod file, so it does not need to be added separately. It is a different library from Create: Dragon Lib (`create_dragon_lib`), which is bundled with Create Enchantment Industry.

## Exposure

A film camera. The list uses 1.6.0, the newest release for 1.19.2. Photographs are saved in the world folder (`data/exposures`), one file per frame, so a world backup includes them. When a player looks at their own photograph, the game also saves it as a PNG in the `exposures` folder of their instance; `SavePhotographs` in `config/exposure-client.toml` turns this off.

## Food and ME Requester

Create: Central Kitchen 1.3.11.c has recipes that use the item `seasonals:roasted_pumpkin`, which newer versions of Seasonals no longer have. Six corrected recipes using `seasonals:pumpkin_puree` are in `kubejs/data/create_central_kitchen` and `kubejs/data/seasonals`.

Twilight's Flavors & Delight was made for a different version of Neapolitan, so its four milkshake cauldrons had no models. The corrected files are in `config/openloader/resources/Log Fixes/assets/twilightdelight`.

ME Requester works with our own AE2 12.10.0 build. When adding AE2 add-ons, `packwiz curseforge add` may replace that build with the official AE2 12.9.12, so restore `mods/applied-energistics-2.pw.toml` after adding such a mod.

## Quest book

FTB Quests requires FTB Library, FTB Teams and Item Filters. FTB XMod Compat connects the book to JEI and EMI, so that clicking an item in a task shows its recipe. All five must be installed for players and on the server. They are All Rights Reserved, so the entries must point to CurseForge.

FTB Teams works alongside the parties from Open Parties and Claims. Do not disable those parties (`enabled` in `[serverConfig.parties]`), because members of old parties would lose access to their claims. Anyone in the same FTB team as a player also has access to that player's claims. Do not add FTB Chunks, because it is a second claim system.

About the book's content: [questbook.md](questbook.md).

## Client and server

The `side` field says where a mod is needed:

- `client`: client only. The server skips it.
- `both`: client and server, also used when there was any doubt.
- `server`: server only. Players do not get it, not even in single-player.

Some mod pages mark mods such as NetherPortalFix or Let Me Despawn as server-side. Here they stay as `both`, because they are needed in single-player. Only server extras are marked `server`, such as BlueMap or the `/home` and `/tpa` commands.

Check the `side` field after adding a mod. packwiz copies it from the mod's page, where it is sometimes wrong. A mod with blocks, items, mobs or recipes must have `both`, otherwise players will not be able to join the server.

Our own mod, [Dryguy Essentials](../addons/dryguy-essentials/README.md) (page in Polish; `mods/dryguy_essentials-*.jar`), must be on both sides in the same version. It holds all of the pack's patches: it restores Every Compat blocks, protects old worlds, removes memory leaks and so on. Without it a player cannot join the server, and an old world opened even once without it will lose some of its blocks and items.

The patches match specific mod versions, including Twilight Forest 4.2.1518, Blueprint 6.2.0, TerraBlender 2.0.1.166, Simple Backups 2.1.15, PneumaticCraft 4.3.15, Mekanism 10.3.9, Effortless Building 3.5, FerriteCore 5.0.3, AE2WTLib 12.9.7, ME Requester 1.1.4, Farmer's Delight 1.2.4, Immersive Aircraft 0.7.11, FramedBlocks 6.8.6, Ensorcellation 4.3.1 and Open Parties and Claims 0.34.x. After one of these versions changes, the game may stop during startup and say which version it expects. The patch then has to be checked. The full table is in the mod's description.

Installing and updating the server: [server/README.md](../server/README.md).

## Performance mods

DoesPotatoTick freezes mobs that are more than 4 chunks away from a player (2 vertically). `config/doespotatotick-common.toml` adds exceptions for MineColonies, Little Logistics, More Minecarts, Steam 'n' Rails, Create Big Cannons, Immersive Aircraft, Man of Many Planes and regular minecarts, because otherwise colonists and transport stop when the player walks away. Any new mod with vehicles or working mobs has to be added there. `config/defaultoptions/extra/config/doespotatotick-client.toml` turns off hiding of frozen mobs.

Alternate Current calculates redstone dust in its own way. Contraptions that depend on update order may behave differently than in regular Minecraft.

Swiftboot makes the game start faster, from the second launch on. It is a port of only the loading part of the original mod. After the mod list changes, the next start is slower because the cache is rebuilt. To start once without it, add `-Dswiftboot.disable=true` to the Java arguments.

Do not add back LazyDFU (ModernFix does the same thing) or FPS Reducer (Dynamic FPS already limits FPS in the background). Noisium and Put a Plug in It override the same methods as ModernFix and FerriteCore.

## Default graphics settings

Default Options copies the starting settings into a new instance. `config/defaultoptions/options.txt` becomes `options.txt`, and files from `config/defaultoptions/extra/` go to the same path in the game folder, for example `extra/config/embeddium-options.json` to `config/embeddium-options.json`. A file that the player already has is not changed.

[Dryguy Essentials](../addons/dryguy-essentials/docs/vividcolors.md) (page in Polish) makes the world's colors more vivid in every graphics mode, by 25% by default. The slider is in the video settings, on the Quality page. It replaces packs such as Vibrant Vanilla, which require Fabulous graphics. It only works on the player's side.

`extra/config/sodiumdynamiclights-client.toml` sets the `FAST` mode (lights refreshed every 250 ms) and turns on light from entities, items, TNT and creepers. The default `REALTIME` mode (every 50 ms) rebuilds terrain about twice as often and causes stutter with thrown torches and lit TNT.

`extra/config/sodiumextras-client.toml` turns off the Sodium Extras option "Hide JEI and EMI Until Searching". By default it leaves the EMI list on the right empty until something is typed into the search field. Sodium Extras adds the remaining settings itself.

Do not add `config/embeddium-options.json`, `config/sodiumdynamiclights-client.toml` or `options.txt` directly to the pack, because an update would overwrite players' settings.

## RAM

| | Value | Where it is set |
|---|---|---|
| Minimum | 6 GB | `required_ram` in `config/valhelsia_tweaks-client.toml`. Below this value the game shows a warning at startup, which can be skipped. |
| Recommended | 8 GB | `recommended_ram` in the same file (the warning text) and `RECOMMENDED_RAM_MB` in `tools/export-client.py`. |
| Maximum | 10 GB | `MAX_MEMORY_GB` in `kubejs/client_scripts/memory_notice.js`. Above this value the player gets a chat message after entering a world. The number also appears in the texts in `kubejs/assets/valhelsia/lang` and `kubejs/assets/valhelsia_tweaks/lang`. |

Block and item models are loaded only when they have to be drawn (`mixin.perf.dynamic_resources=true` in `config/modernfix-mixins.properties`). This saves about 1.3 GB of memory. The option needs a [fix in Dryguy Essentials](../addons/dryguy-essentials/docs/dynamicmodels.md) (page in Polish), because without it connected textures and elevator arrows disappear. After adding a mod that changes models, check its blocks in the game.

The pack only warns. Memory is allocated by the launcher. When importing a new instance, Prism sets the recommended value from the zip file (at most 90% of the computer's memory). When updating an existing instance, it leaves the value unchanged.

Create the file for players with `python3 tools/export-client.py FILE.zip`. `packwiz curseforge export` on its own does not save the recommended memory.

## Working with the list

Run these commands in the repository's root folder.

| What you want to do | Command |
|---|---|
| Add a mod from CurseForge | `packwiz curseforge add <name or link>` |
| Add a mod from Modrinth | `packwiz modrinth add <name or link>` |
| Update one mod | `packwiz update <name>` |
| Remove a mod | `packwiz remove <name>` |
| Show the list | `packwiz list` |
| Refresh the file index | `packwiz refresh` |

After every change in `config`, `kubejs` or other pack files, run `packwiz refresh` and include `index.toml` and `pack.toml` in the same commit. Without this the checksums will not match and installation will fail.

Changing mods in Prism does not change this list. The update has to be entered here as well.
