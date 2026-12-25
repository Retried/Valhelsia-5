// priority: 10

/**
 * @file Wood chip and stick recipes that leave out Chip Wood.
 *
 * Chip Wood from Create Diesel Generators costs 4 Wood Chips and counts as planks. Crushing it gives more than that
 * back, and so does sawing it into sticks and cutting those into chips. The recipes stay the same for other wood.
 */
ServerEvents.recipes(event => {
  const ID_PREFIX = 'valhelsia:chip_wood/';
  const CHIP = 'createdieselgenerators:wood_chip';

  // Every Compat items are only in the planks tag.
  const WOOD = {
    planks: {
      tag: 'minecraft:planks',
      chipWood: ['createdieselgenerators:chip_wood_block', 'everycomp:q/createdieselgenerators/vertical_chip_wood_planks'],
      chips: 7,
      sticks: 6,
      sawdust: 0.25
    },
    slabs: {
      tag: 'minecraft:wooden_slabs',
      chipWood: ['createdieselgenerators:chip_wood_slab'],
      chips: 3,
      sticks: 3,
      sawdust: 0.125
    },
    stairs: {
      tag: 'minecraft:wooden_stairs',
      chipWood: ['createdieselgenerators:chip_wood_stairs'],
      chips: 5,
      sticks: 9,
      sawdust: 0.375
    }
  };

  Object.keys(WOOD).forEach(name => {
    let wood = WOOD[name];
    let ingredient = {
      type: 'forge:difference',
      base: { tag: wood.tag },
      subtracted: wood.chipWood.map(id => ({ item: id }))
    };

    event.remove({ id: `createdieselgenerators:crushing/wood_chip_${name}` });
    event.custom({
      type: 'create:crushing',
      ingredients: [ingredient],
      results: [{ item: CHIP, count: wood.chips }, { item: CHIP, chance: 0.5 }]
    }).id(`${ID_PREFIX}crushing/${name}`);

    event.remove({ id: `mekanism:sawing/${name}` });
    event.custom({
      type: 'mekanism:sawing',
      input: { ingredient: ingredient },
      mainOutput: { item: 'minecraft:stick', count: wood.sticks },
      secondaryOutput: { item: 'mekanism:sawdust' },
      secondaryChance: wood.sawdust
    }).id(`${ID_PREFIX}sawing/${name}`);
  });
});
