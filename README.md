<div align="center">

<img src="docs/images/banner.png" alt="Youngwilcy ModPack" width="100%">

**English** | [Polski](README.pl.md)

<img src="docs/images/badge-minecraft.svg" alt="Minecraft 1.19.2">
<img src="docs/images/badge-forge.svg" alt="Forge 43.5.2">
<img src="docs/images/badge-java.svg" alt="Java 17">
<img src="docs/images/badge-mods.svg" alt="Mods: 370+">

**Build factories, launch ships made of blocks, learn magic and fly into space.**<br>A big kitchen-sink modpack for playing with friends, with a quest book to guide you.

[What's inside](#whats-inside) · [Quest book](#quest-book) · [Installation](#installation) · [Server](#server) · [Documentation](#documentation) · [Credits](#credits)

</div>

## What's inside

| Area | Mods |
|---|---|
| ⚙️ **Create and add-ons** | trains, cannons, diesel engines, passenger tubes (Hypertube), steam organs, Dreams & Desires, Estrogen, Broken Bad |
| 🚢 **Ships and vehicles** | Valkyrien Skies 2 with Eureka and Valkyrien Sails, tracked vehicles from Trackwork, VS Hose Connectors, Immersive Aircraft |
| 🏭 **Technology** | Mekanism, Immersive Engineering, PneumaticCraft, Applied Energistics 2, Integrated Dynamics, CC: Tweaked |
| 🔮 **Magic** | Ars Nouveau, Botania, Iron's Spells 'n Spellbooks, Malum, Forbidden & Arcanus |
| 🧬 **Living machines** | Biomancy |
| 🌌 **Dimensions and space** | Twilight Forest, Aether, Blue Skies, Deeper and Darker, planets and space stations from Ad Astra |
| 🏡 **Building and everyday life** | MineColonies, Farmer's Delight, Supplementaries, FramedBlocks, Exposure, Effortless Building |

<table>
<tr>
<td width="50%"><img src="docs/images/airship.jpg" alt="An airship with a Eureka engine"><br><sub>An airship with a Eureka engine</sub></td>
<td width="50%"><img src="docs/images/tracks.jpg" alt="A tracked vehicle built with Trackwork"><br><sub>A tracked vehicle built with Trackwork</sub></td>
</tr>
<tr>
<td width="50%"><img src="docs/images/hoses.jpg" alt="Ship connectors from VS Hose Connectors"><br><sub>Ship connectors from VS Hose Connectors</sub></td>
<td width="50%"><img src="docs/images/organ.jpg" alt="A steam organ from Create: Sound of Steam on a flying ship"><br><sub>A steam organ from Create: Sound of Steam on a flying ship</sub></td>
</tr>
</table>

The pack also has its own mod, [Dryguy Essentials](addons/dryguy-essentials/README.md) (page in Polish). It fixes crashes, memory leaks, lost items and conflicts between the mods.

## Quest book

<img src="docs/images/trophies.jpg" alt="The trophy collection with the Youngwilcy Star in the middle" align="right" width="340">

Almost 300 quests in 16 chapters explain the mods step by step: what something is, what it is for and what to do next.

- Rewards are items that help with the next quest.
- A team shares its progress, and everyone claims their own reward.
- The last page holds the hardest items from 20 mods. Collect them all to get the **Youngwilcy Star**.

The quests are written in Polish.

More: [how the quest book is built](docs/questbook.md).

<br clear="both">

## Installation

There is no public release yet. Players get a zip file with a ready instance for [Prism Launcher](https://prismlauncher.org/).

1. In Prism choose **Add Instance**, then **Import**, and select the zip file.
2. Start the instance. The first start downloads the whole pack, about 1 GB.
3. When a window about Galosphere Delight appears, click **Open missing mods**, save the file in the instance's `minecraft/mods` folder and click **Continue**. This step is needed only once.

From then on, the instance downloads changes to the pack by itself on every start. Worlds, screenshots and key bindings stay as they are. More: [automatic updates](docs/auto-update.md).

| Memory for the game | |
|---|---|
| Minimum | 6 GB |
| **Recommended** | **8 GB** |
| Maximum | 10 GB |

<details>
<summary>Create the zip file yourself</summary>

<br>

You need Python 3.11 or newer. Run this in the repository folder:

```
python3 tools/export-prism.py "Youngwilcy ModPack.zip"
```

</details>

## Server

The server installs from the same mod list as the game, so the versions always match. The scripts for Windows and Linux are in the [`server`](server) folder, and it needs Java 17 and about 8 GB of RAM. Step by step: [server guide](server/README.md).

## Documentation

| Page | What it covers |
|---|---|
| [Mod list](docs/mod-list.md) | how the list works, our own builds, notes on individual mods |
| [Server](server/README.md) | installing, updating and moving a server |
| [Automatic updates in Prism](docs/auto-update.md) | what an update changes and what it keeps |
| [Quest book](docs/questbook.md) | chapters and rules for writing quests |
| [Pack name and branding](docs/pack-name.md) | naming rules, changing the name, icon and logo |

## Credits

This modpack is based on [Valhelsia 5](https://www.curseforge.com/minecraft/modpacks/valhelsia-5) by **ValhelsiaTeam**. The team agreed to it being shared on two conditions: we give them credit, and we do not use their name or logo. ValhelsiaTeam does not make or support this version, so please do not send them questions or bug reports about it.

The full notice for players is in [`CREDITS.txt`](CREDITS.txt), which is included in every copy of the pack.
