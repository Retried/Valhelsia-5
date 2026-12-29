// priority: 10
//   __   ___   _    _  _ ___ _    ___ ___   _       ____ 
//   \ \ / /_\ | |  | || | __| |  / __|_ _| /_\     | ___|
//    \ V / _ \| |__| __ | _|| |__\__ \| | / _ \    |___ \
//     \_/_/ \_\____|_||_|___|____|___/___/_/ \_\   |____/
//

/**
 * @file Recipe additions for Create's crafting methods.
 * 
 * @copyright Valhelsia Inc 2024
 */

/**
 * Create Recipe Event Handler
 */
ServerEvents.recipes(event => {
  const ID_PREFIX = 'valhelsia:create/';

  // Recipes below that KubeJS can't change with replaceInput or replaceOutput.
  const replaceCustom = (oldID, recipeID, recipe) => {
    event.remove({id: oldID});
    event.custom(recipe).id(`${ID_PREFIX}${recipeID}`);
  };

  // Compacting
  // The original recipes make ingots of a mod that isn't in the pack.
  ['bronze', 'steel'].forEach((metal) => {
    replaceCustom(`createbigcannons:compacting/forge_${metal}_ingot`, `compacting/ingot_${metal}_from_molten_${metal}`, {
      type: 'create:compacting',
      ingredients: [{ fluidTag: `forge:molten_${metal}`, amount: 90 }],
      results: [{ item: `mekanism:ingot_${metal}` }]
    });
  });

  // Pressurizing
  // The original recipe needs sulfur that nothing makes.
  replaceCustom('vintageimprovements:pressurizing/sulfur_dioxide', 'pressurizing/sulfur_dioxide', {
    type: 'vintageimprovements:pressurizing',
    secondaryFluidOutput: 0,
    heatRequirement: 'heated',
    ingredients: [{ tag: 'forge:dusts/sulfur' }],
    results: [{ fluid: 'vintageimprovements:sulfur_dioxide', amount: 1000 }],
    processingTime: 600
  });

  // Rolling
  // Same rods as from the Metal Press.
  ['constantan', 'lead', 'nickel', 'silver', 'uranium'].forEach((metal) => {
    replaceCustom(`vintageimprovements:rolling/${metal}_ingot`, `rolling/stick_${metal}`, {
      type: 'createaddition:rolling',
      input: { tag: `forge:ingots/${metal}` },
      result: { item: `immersiveposts:stick_${metal}`, count: 2 }
    });
  });

  // Filling
  event.recipes.create.filling('irons_spellbooks:blood_vial', [Fluid.of('biomesoplenty:blood 250'), 'minecraft:glass_bottle']).id(`${ID_PREFIX}filling/blood_vial`);

  // Mechanical Crafting
  event.recipes.create.mechanical_crafting('valhelsia_structures:dungeon_door', [
    'CCCC',
    'HWWH',
    'CWWC',
    'HSSH',
    'CCCC'
  ], {
    C: '#forge:ingots/cast_iron',
    W: 'minecraft:dark_oak_planks',
    H: 'create:shaft',
    S: '#forge:plates/cast_iron',
  }).id(`${ID_PREFIX}mechanical_crafting/dungeon_door`);

  event.recipes.create.mechanical_crafting('create_dd:kinetic_motor', [
    ' S ',
    'PMP',
    'PCP',
    ' K '
  ], {
    S: 'create:shaft',
    P: '#forge:plates/iron',
    M: 'create:precision_mechanism',
    C: 'create:andesite_casing',
    K: 'create_dd:kinetic_mechanism',
  }).id(`${ID_PREFIX}mechanical_crafting/kinetic_motor`);

  event.recipes.create.mechanical_crafting('create_connected:fan_seething_catalyst', [
    'N',
    'E',
    'B'
  ], {
    N: 'minecraft:netherite_scrap',
    E: 'create_connected:empty_fan_catalyst',
    B: 'create:blaze_cake',
  }).id(`${ID_PREFIX}mechanical_crafting/fan_seething_catalyst`);

  // VMod. What the toolgun may do in survival is set in config/VModData and in Dryguy Essentials.
  event.recipes.create.mechanical_crafting('the_vmod:toolgun', [
    ' SSSS',
    'NMXMR',
    ' EH  ',
    ' N   '
  ], {
    S: 'create:sturdy_sheet',
    N: '#forge:ingots/netherite',
    M: 'create:precision_mechanism',
    X: 'minecraft:nether_star',
    R: 'create:rope_pulley',
    E: 'create:electron_tube',
    H: 'create:mechanical_piston',
  }).id(`${ID_PREFIX}mechanical_crafting/toolgun`);

  // Mixing
  event.recipes.create.mixing([Fluid.of('minecraft:milk 250')], [Fluid.of('minecraft:water 250'), '#modpack:nuts']).heated().id(`${ID_PREFIX}mixing/milk_from_nuts`);
  event.recipes.create.mixing([Fluid.of('immersiveengineering:phenolic_resin 250')], [Fluid.of('immersiveengineering:acetaldehyde 250'), 'darkerdepths:resin']).heated().id(`${ID_PREFIX}mixing/phenolic_resin_from_resin`);

});