// priority: 10
//   __   ___   _    _  _ ___ _    ___ ___   _       ____ 
//   \ \ / /_\ | |  | || | __| |  / __|_ _| /_\     | ___|
//    \ V / _ \| |__| __ | _|| |__\__ \| | / _ \    |___ \
//     \_/_/ \_\____|_||_|___|____|___/___/_/ \_\   |____/
//

/**
 * @file Shapeless recipe additions for Valhelsia 5.
 * @copyright Valhelsia Inc 2022-2024
 * @see shaped.js
 */

/**
 * Shapeless Recipe Event Handler
 */
ServerEvents.recipes(event => {
  const ID_PREFIX = 'valhelsia:crafting/';

  // Minecraft
  event.shapeless('minecraft:yellow_dye', 'forbidden_arcanus:yellow_orchid').id(`${ID_PREFIX}yellow_dye_from_yellow_orchid`);

  // Biomes 'o' Plenty
  event.shapeless('2x biomesoplenty:orange_sand', ['minecraft:sand', 'minecraft:red_sand']).id(`${ID_PREFIX}orange_sand`);
  event.shapeless('4x biomesoplenty:webbing', 'minecraft:cobweb').id(`${ID_PREFIX}webbing`);  

  // Create Crafts & Additions
  event.shapeless('createaddition:iron_wire', ['#forge:plates/iron', 'immersiveengineering:wirecutter']).id(`${ID_PREFIX}iron_wire_from_cutting`);

  // Create: Dreams & Desires
  // Breccia comes only from world generation, which is turned off in config/create_dd-common.toml.
  // The other stones of the mod have recipes of their own.
  event.shapeless('2x create_dd:breccia', ['create_dd:gabbro', 'minecraft:gravel']).id(`${ID_PREFIX}breccia`);

  // Darker Depths
  event.shapeless('darkerdepths:mossy_grimestone', ['darkerdepths:grimestone', 'darkerdepths:glowspire']).id(`${ID_PREFIX}mossy_grimestone`);

  // Ecologics
  event.shapeless('4x ecologics:surface_moss', 'minecraft:moss_block').id(`${ID_PREFIX}surface_moss`);  

  // Engineer's Decor
  event.shapeless('engineersdecor:clinker_brick_block', ['engineersdecor:clinker_brick_slab', 'engineersdecor:clinker_brick_slab']).id(`${ID_PREFIX}clinker_brick_slab_to_clinker_brick_block`);

  // Farmer's Delight
  event.shapeless('farmersdelight:organic_compost', [
    'minecraft:dirt', 
    'farmersdelight:straw',
    'farmersdelight:straw',
    'minecraft:bone_meal',
    'minecraft:bone_meal',
    '#forge:dusts/wood',
    '#forge:dusts/wood',
    '#forge:dusts/wood',
    '#forge:dusts/wood'
  ]).id(`${ID_PREFIX}compost_from_sawdust`);

  event.shapeless('farmersdelight:barbecue_stick', [
    '#forge:vegetables/tomato',
    '#forge:vegetables/onion',
    '#modpack:cooked_proteins',
    '#forge:rods/wooden',
  ]).id(`${ID_PREFIX}barbecue_stick`);

  event.shapeless('farmersdelight:stuffed_potato', [
    'minecraft:baked_potato',
    '#forge:vegetables/onion',
    '#modpack:cooked_proteins',
  ]).id(`${ID_PREFIX}stuffed_potato`);

  // Neapolitan
  // Create: Central Kitchen turns this recipe off.
  event.shapeless('4x neapolitan:chocolate_bar', [
    '#forge:milk',
    'minecraft:cocoa_beans',
    'minecraft:cocoa_beans',
    'minecraft:sugar'
  ]).id(`${ID_PREFIX}chocolate_bar`);

  // Peculiars
  // The mod still asks for the old ID of the Passion Fruit.
  event.shapeless('peculiars:passionfruit_ice_cream', [
    'minecraft:bowl',
    'atmospheric:passion_fruit',
    '#forge:milk',
    'neapolitan:ice_cubes',
    'minecraft:sugar'
  ]).id(`${ID_PREFIX}passionfruit_ice_cream`);

  event.shapeless('peculiars:tropical_salad', [
    'atmospheric:aloe_leaves',
    'atmospheric:aloe_leaves',
    'atmospheric:yucca_fruit',
    'atmospheric:passion_fruit',
    'minecraft:bowl',
    'minecraft:sugar'
  ]).id(`${ID_PREFIX}tropical_salad`);

  // Quark
  event.shapeless('2x quark:myalite', ['minecraft:cobblestone', 'minecraft:amethyst_block', 'quark:myalite_crystal']).id(`${ID_PREFIX}myalite`);
  event.shapeless('quark:dusky_myalite', ['ars_nouveau:sourcestone', 'quark:myalite']).id(`${ID_PREFIX}dusky_myalite`);

  // Supplementaries
  event.shapeless('supplementaries:antique_ink', ['minecraft:ink_sac', 'minecraft:glass_bottle', '#modpack:ash']).id(`${ID_PREFIX}antique_ink`);

  // Tetra
  event.shapeless('tetra:forged_platform', ['tetra:forged_platform_slab', 'tetra:forged_platform_slab']).id(`${ID_PREFIX}forged_platform_slab_to_forged_platform`);

  // Vertical Slabs Compat
  event.shapeless('v_slab_compat:create/waxed_copper_shingle_vertical_slab', ['v_slab_compat:create/copper_shingle_vertical_slab', '#modpack:wax']).id(`${ID_PREFIX}waxed_copper_shingle_vertical_slab`);
  event.shapeless('v_slab_compat:create/waxed_exposed_copper_shingle_vertical_slab', ['v_slab_compat:create/exposed_copper_shingle_vertical_slab', '#modpack:wax']).id(`${ID_PREFIX}waxed_exposed_copper_shingle_vertical_slab`);
  event.shapeless('v_slab_compat:create/waxed_oxidized_copper_shingle_vertical_slab', ['v_slab_compat:create/oxidized_copper_shingle_vertical_slab', '#modpack:wax']).id(`${ID_PREFIX}waxed_oxidized_copper_shingle_vertical_slab`);
  event.shapeless('v_slab_compat:create/waxed_weathered_copper_shingle_vertical_slab', ['v_slab_compat:create/weathered_copper_shingle_vertical_slab', '#modpack:wax']).id(`${ID_PREFIX}waxed_weathered_copper_shingle_vertical_slab`);
  event.shapeless('v_slab_compat:create/waxed_copper_tile_vertical_slab', ['v_slab_compat:create/copper_tile_vertical_slab', '#modpack:wax']).id(`${ID_PREFIX}waxed_copper_tile_vertical_slab`);
  event.shapeless('v_slab_compat:create/waxed_exposed_copper_tile_vertical_slab', ['v_slab_compat:create/exposed_copper_tile_vertical_slab', '#modpack:wax']).id(`${ID_PREFIX}waxed_exposed_copper_tile_vertical_slab`);
  event.shapeless('v_slab_compat:create/waxed_oxidized_copper_tile_vertical_slab', ['v_slab_compat:create/oxidized_copper_tile_vertical_slab', '#modpack:wax']).id(`${ID_PREFIX}waxed_oxidized_copper_tile_vertical_slab`);
  event.shapeless('v_slab_compat:create/waxed_weathered_copper_tile_vertical_slab', ['v_slab_compat:create/weathered_copper_tile_vertical_slab', '#modpack:wax']).id(`${ID_PREFIX}waxed_weathered_copper_tile_vertical_slab`);
  event.shapeless('v_slab_compat:enlightened_end/waxed_bismuth_sheet_vertical_slab', ['v_slab_compat:enlightened_end/bismuth_sheet_vertical_slab', '#modpack:wax']).id(`${ID_PREFIX}waxed_bismuth_sheet_vertical_slab`);

  // VMod: sends a redstone signal to hydraulics
  event.shapeless('the_vmod:simple_messager', ['create:redstone_link', 'create:brass_casing', 'create:electron_tube']).id(`${ID_PREFIX}simple_messager`);
});
