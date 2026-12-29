# Quest book

**English** | [Polski](questbook.pl.md)

A guide that leads the player through most of the mods in the pack. It runs on FTB Quests. The files are in `config/ftbquests/quests/`:

- `data.snbt` and `chapter_groups.snbt`: the book's settings and its four chapter groups. Chapter authors do not change them.
- `chapters/<name>.snbt`: one chapter, including its texts.

Run `packwiz refresh` after every change, as with other files in `config`.

## Chapters

The quests are written in Polish, and so are the chapter file names.

| NN | File | Mods | Quests |
|---|---|---|---|
| 01 | `start` (getting started) | Akashic Tome, Sophisticated Backpacks, Waystones, Storage Drawers, Nature's Compass, Carry On, Open Parties and Claims, Shoppy | 14 |
| 02 | `jedzenie` (food) | Farmer's Delight, Cooking for Blockheads, Brewin' and Chewin', Farmer's Respite, Neapolitan, Slice & Dice, Nether's Delight | 12 |
| 03 | `budowanie` (building) | Supplementaries, Quark, FramedBlocks, Rechiseled, Exposure, Design n' Decor, Copycats+, Effortless Building, Elevator Mod, Joy of Painting, Etched, Fairy Lights, Clayworks, Decorative Blocks, Create Deco, Valhelsia Furniture, Interiors, Chalk, XercaMusic, Engineer's Decor | 26 |
| 04 | `create` | Create, Vintage Improvements, Crafts & Additions, Steam 'n' Rails, Enchantment Industry, Diesel Generators, Ore Excavation, Big Cannons, Create Utilities, Dreams & Desires, Hypertube, Smarter Contraption Storage, Sound of Steam, Railways Navigator, Create Connected, Estrogen, Broken Bad | 41 |
| 05 | `immersive_engineering` | Immersive Engineering, Immersive Petroleum | 28 |
| 06 | `mekanism` | Mekanism, Generators, Tools, Additions | 30 |
| 07 | `pneumaticcraft` | PneumaticCraft, Compressed Creativity | 27 |
| 08 | `ae2` | Applied Energistics 2, Wireless Terminals, Applied Mekanistics, ME Requester, Ars Énergistique, Applied Botanics | 29 |
| 09 | `automatyzacja` (automation) | Integrated Dynamics and Tunnels, Modular Routers, Flux Networks, Ender Storage, CC: Tweaked, Integrated Terminals, Dark Utilities, Advanced Peripherals, Engineer's Decor | 28 |
| 10 | `magia` (magic) | Ars Nouveau with Ars Elemental, Botania, Iron's Spells, Malum, Forbidden & Arcanus, Ars Creo, Too Many Glyphs | 35 |
| 11 | `swiat_i_walka` (world and combat) | Tetra, Artifacts, Alex's Mobs, Aquamirae, Domestication Innovation, Spirit, Biomancy, Guard Villagers, Goblin Traders, YUNG's Better Dungeons, YUNG's Better Desert Temples, The Conjurer | 29 |
| 12 | `kolonie` (colonies) | MineColonies, Domum Ornamentum | 17 |
| 13 | `statki` (ships) | Valkyrien Skies with Eureka, Valkyrien Sails, Immersive Aircraft, Man of Many Planes, Trackwork, VS Hose Connectors, Little Logistics, Little Contraptions, More Minecarts | 22 |
| 14 | `wymiary` (dimensions) | Twilight Forest, Aether, Blue Skies, Deeper and Darker, Enlightend | 25 |
| 15 | `kosmos` (space) | Ad Astra, Ad Astra Giselle Addon | 17 |
| 16 | `trofea` (trophies) | the hardest item from each of 20 mods, and the Youngwilcy Star for all of them | 21 |

## Format

The file header (`id`, `group`, `order_index`, `filename`) stays unchanged. You may improve the chapter's `title`, `subtitle` and `icon`. A quest looks like this (with the texts in Polish, as in the book):

```
{
	id: "5104000000000200"
	x: 2.0d
	y: 0.0d
	title: "Pierwszy obrót"
	description: [
		"Pierwszy akapit."
		""
		"Drugi akapit, z &6wyróżnionym&r słowem."
	]
	dependencies: ["5104000000000100"]
	tasks: [{ id: "5104000000000210", type: "item", item: "create:water_wheel" }]
	rewards: [{ id: "5104000000000221", type: "item", item: "minecraft:iron_ingot", count: 5 }]
}
```

**Identifiers** have 16 characters: `51` + `NN` + `00000000` + `QQ` + `KK`.

- `NN` is the chapter number from the table, and `QQ` is the quest number within the chapter, in hexadecimal starting from `01`.
- `KK` is `00` for the quest, `10`–`1F` for its tasks and `21`–`2F` for its rewards.
- Do not change the identifier of a quest that is already in `main`, because players would lose their progress in it.

**Tasks:**

| `type` | Fields | When |
|---|---|---|
| `item` | `item`, optionally `count: 4L` | the default choice; the item is detected automatically and the player keeps it |
| `kill` | `entity`, `value: 1L` | bosses and mobs |
| `dimension` | `dimension` | entering a dimension |
| `advancement` | `advancement`, `criterion: ""` | when the mod has a matching advancement |
| `checkmark` | `title` | only when the action cannot be detected; the player ticks it off |

Any item from a tag: `item: { id: "itemfilters:tag", Count: 1b, tag: { value: "minecraft:planks" } }`. Such a task must have its own `title` and `icon`.

**Rewards** are always items (`type: "item"`), with no experience. Write `count` without the letter `L`, 32 items at most. Every team member claims their own reward.

- In the middle of a path, give a decent portion of materials for the next quest. The reward should be noticeable, but the player makes the finished item on their own.
- Work out the amounts from the recipe or structure: give at most what the next quest will really use, so that leftovers do not clutter the inventory.
- A reward must not settle the next quest right away. Work out what can be made from it: it should cover half of the task at most, and the missing part should take some work, not a single stick.
- Add something that helps in using what this quest is about: an upgrade, a tool or a second machine, for example a second Inscriber. Instead of speed upgrades, give ones that save or store energy, because the player has little power early on.
- Do not give worthless things such as cobblestone or plain furnaces, or large amounts of machine blocks that could be used to build walls.
- A simple quest, especially early on, can give a portion of interesting food. No soups, drinks, ice cream or anything on a stick: eating it must not leave a bowl, bottle or stick behind.
- The last quest of a branch or chapter gives an important item from the mod, preferably one the book has not shown yet. The player should think "what cool things can I do with this?".
- A reward must not complete a task in another quest by itself. `check` watches for this; without `--data` it does not check tag tasks.
- Number new rewards from `21`. The number `20` belonged to the former experience rewards, and anyone who claimed one would not receive the item.

**Layout:** the first quest (`QQ` = `01`) is at 0, 0 and is the only one without dependencies. Place the following ones to the right, 2 units apart, and branches up and down by 1.5–2. Quests must not overlap, and dependency lines must not cross or pass through the icons of other quests; `check` watches for this. Dependencies only lead to quests in the same chapter.

**The `trofea` chapter** is an exception: its 20 quests have no dependencies, and the one in the middle (`QQ` = `01`) depends on all of them. When you add a quest, add it to those dependencies; `check` watches for this. The middle quest has `progression_mode: "linear"`, because otherwise it could be ticked off right away. Its reward, `kubejs:youngwilcy_star`, is defined in `kubejs/startup_scripts/items.js` and has no recipe and no function.

## Style

- Write in Polish, addressing the player directly ("ty"), in simple sentences. Assume that the player knows Minecraft but does not know the mod.
- A quest answers three questions: what is it, why do it, and what is the next step. 2–5 sentences are enough.
- Give the names of items, blocks and mods in English, exactly as in the game. Most mods have no Polish translation, and wikis and guidebooks use the same names.
- Write a plain `&` as `\\&` (for example `"Crafts \\& Additions"`) and `{` as `\\{`. Otherwise the game shows a red error message instead of the line.
- Do not copy recipes or numbers from them. The player clicks the item in a task to see the recipe, and the pack changes some recipes.
- Refer to the mod's guidebook if it has one. The player gets it in the Akashic Tome. Create items have in-game tutorials (hold W over the item).
- In the first quest, say what the chapter is about and what is needed to start.
- Warn about anything that can destroy a base or kill the player.

## Examples from other packs

We follow their **order and layout**: what comes first, what depends on what, and where the branches are. We write our own texts, because the quest books of other packs are usually protected by copyright. Do not copy or translate them.

These 1.19.2 packs are worth a look (the quests are in the zip, in `overrides/config/ftbquests/quests/chapters`):

- **E9**: [Enigmatica 9 1.27.0](https://mediafilez.forgecdn.net/files/8161/103/Enigmatica9-1.27.0.zip), the best example for tech mods. Skip the `*_expert` files.
- **ATM8**: [All the Mods 8 1.0.23](https://mediafilez.forgecdn.net/files/4704/615/All%20the%20Mods%208-1.0.23.zip), a good example for magic and dimensions.
- **CK**: [Crafted Knowledge 1.0.10](https://mediafilez.forgecdn.net/files/4688/410/Crafted%20Knowledge-1.0.10.zip), a guide-style pack with short chapters for beginners.
- **CA**: [Create Airships 1.2.0](https://mediafilez.forgecdn.net/files/4719/34/create-airships-1.2.0.zip).

| Chapter | What to look at |
|---|---|
| `start` | CK `start`, `storage_beginner`; ATM8 `welcome`, `storage`; E9 `storage` |
| `jedzenie` | CK `cooking`, `farming_beginner`; ATM8 `food_and_farming` |
| `budowanie` | CK `building`; E9 `building` |
| `create` | E9 `create`; CK `create_beginner`, `create_casual`, `create_advanced` |
| `immersive_engineering` | E9 `immersive_engineering` |
| `mekanism` | E9 `mekanism`; CK `mekanism_beginner`; ATM8 `mekanism_reactors` |
| `pneumaticcraft` | E9 `pneumaticcraft_repressurized`; CK `pc_casual` |
| `ae2` | E9 `applied_energistics_2`; CK `ae2_casual` |
| `automatyzacja` | E9 `automation`; CK `id_beginner`, `computercraft_casual`, `ender_storage` |
| `magia` | E9 and ATM8 `ars_nouveau`; ATM8 `botania`; CK `botania_beginner` |
| `swiat_i_walka` | CK `mobs`; E9 `adventure`, `tools` |
| `statki` | CA `getting_started` |
| `wymiary` | ATM8 `twilight_forest`, `blue_skies` |
| `kosmos` | CK `ad_astra_casual` |

These packs have no example for `kolonie`, so follow the order in the MineColonies guidebook. To print only the order, without texts, use `python3 tools/questbook.py outline FILE.snbt`.

## Checking

It must be possible to complete every quest in survival mode.

1. Run `python3 tools/questbook.py check <chapter> --data <folder>`. The script checks the format, identifiers, dependencies, layout, and whether the items, mobs, dimensions and advancements exist in the pack. There must be no errors.
2. Check the warning "nie ma receptury" ("no recipe"; the script's messages are in Polish) by hand: does the item drop from a mob, come from a chest or grow in the world? If you do not know where to get it, change the task. Do not use creative-only items.
3. A recipe alone is not enough. Look in `recipes.tsv` at what the item is made from, and check the pack's changes in `kubejs/server_scripts/recipes` and `kubejs/data`.
4. Check in the guidebook or on the wiki that the description matches the mod version in `mods/`. Many mods work differently in newer versions.

The `--data` folder is a dump from a running server of the pack: `items.tsv` (items and names), `recipes.tsv`, `loot.tsv`, `tags.tsv`, `entities.txt`, `dimensions.txt` and `advancements.txt`. It is not in the repository because it changes with every mod. To find an item, use `python3 tools/questbook.py find "water wheel" --data <folder>`.

## In-game editor

Do not save the book from the in-game editor straight to the repository. The editor changes the order of fields in all the files.
