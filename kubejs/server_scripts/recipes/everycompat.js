// priority: 10

/**
 * @file Recipes for Every Compat items that have none.
 *
 * Every Compat copies the recipe of the oak version and swaps the wood. When a wood has no stripped log, bark block
 * or slab under a name it knows, it logs "recipe template returned null" and the item cannot be crafted.
 */
ServerEvents.recipes(event => {
  const ID_PREFIX = 'valhelsia:crafting/every_compat/';

  const add = (item, count, pattern, key) => {
    event.shaped(Item.of(`everycomp:${item}`, count), pattern, key).id(ID_PREFIX + item);
  };

  const ARCHWOOD = ['blue', 'green', 'purple', 'red'];

  // Decorative Blocks beams. Uses the plain log where the wood has no stripped one.
  const BEAMS = {
    'ad_astra/aeronos': 'ad_astra:aeronos_stem',
    'ad_astra/strophar': 'ad_astra:strophar_stem',
    'ars_nouveau/archwood': ARCHWOOD.map(color => `ars_nouveau:${color}_archwood_log`),
    'blue_skies/crystallized': 'blue_skies:crystallized_log',
    'enlightened_end/cerulean': 'enlightened_end:cerulean_log',
    'forbidden_arcanus/edelwood': 'forbidden_arcanus:edelwood_log',
    'forbidden_arcanus/fungyss': 'forbidden_arcanus:fungyss_stem',
    'integrateddynamics/menril': 'integrateddynamics:menril_log_stripped',
    'valhelsia_structures/lapidified_jungle': 'valhelsia_structures:lapidified_jungle_log'
  };

  Object.keys(BEAMS).forEach(wood => {
    add(`db/${wood}_beam`, 2, ['L', 'L'], { L: BEAMS[wood] });
  });
  // Two bamboo blocks on top of each other already make sticks.
  add('db/quark/bamboo_beam', 4, ['LL', 'LL'], { L: 'quark:stripped_bamboo_block' });

  // Quark posts. Uses the log where the wood has no block with bark on all sides.
  const POSTS = {
    'ad_astra/aeronos': 'ad_astra:aeronos_stem',
    'ad_astra/glacian': 'ad_astra:glacian_log',
    'ad_astra/stripped_glacian': 'ad_astra:stripped_glacian_log',
    'ad_astra/strophar': 'ad_astra:strophar_stem',
    'ars_nouveau/archwood': ARCHWOOD.map(color => `ars_nouveau:${color}_archwood_wood`),
    'botania/dreamwood': 'botania:dreamwood',
    'botania/livingwood': 'botania:livingwood',
    'botania/stripped_dreamwood': 'botania:stripped_dreamwood',
    'botania/stripped_livingwood': 'botania:stripped_livingwood',
    'enlightened_end/cerulean': 'enlightened_end:cerulean_log',
    'forbidden_arcanus/edelwood': 'forbidden_arcanus:edelwood_log'
  };

  Object.keys(POSTS).forEach(wood => {
    add(`q/${wood}_post`, 8, ['W', 'W', 'W'], { W: POSTS[wood] });
  });

  // These mods have their own posts with the usual recipe, so the Every Compat ones are made from those.
  ['atmospheric:grimwood', 'atmospheric:rosewood', 'upgrade_aquatic:driftwood'].forEach(wood => {
    let [mod, name] = wood.split(':');
    ['', 'stripped_'].forEach(prefix => {
      add(`q/${mod}/${prefix}${name}_post`, 1, ['P'], { P: `${mod}:${prefix}${name}_post` });
    });
  });

  // Domum Ornamentum cactus planks have no slab, fence or trapdoor, so oak ones fill in, as in Every Compat's own
  // recipes. The planks sit where they keep each recipe different from the oak and full-block versions.
  const CACTUS_PLANKS = {
    'domum_ornamentum/cactus': 'domum_ornamentum:green_cactus_extra',
    'domum_ornamentum/cactus_extra': 'domum_ornamentum:cactus_extra'
  };

  Object.keys(CACTUS_PLANKS).forEach(wood => {
    let P = CACTUS_PLANKS[wood];
    let S = 'minecraft:oak_slab';
    let C = '#forge:chests/wooden';
    let R = '#forge:rods/wooden';

    add(`db/${wood}_beam`, 2, ['P', 'L'], { P: P, L: 'minecraft:cactus' });
    add(`db/${wood}_seat`, 2, ['P', 'F'], { P: P, F: 'minecraft:oak_fence' });
    add(`fd/${wood}_cabinet`, 1, ['PPP', 'D D', 'PPP'], { P: P, D: 'minecraft:oak_trapdoor' });
    add(`sd/${wood}_half_drawers_1`, 1, ['SPS', ' C ', 'SPS'], { P: P, S: S, C: C });
    add(`sd/${wood}_half_drawers_2`, 2, ['SCS', 'SPS', 'SCS'], { P: P, S: S, C: C });
    add(`sd/${wood}_half_drawers_4`, 4, ['CSC', 'SPS', 'CSC'], { P: P, S: S, C: C });
    add(`tf/${wood}_banister`, 3, ['SPS', 'R R'], { P: P, S: S, R: R });
    add(`vf/${wood}_stool`, 2, ['PSP', 'R R'], { P: P, S: S, R: R });
  });
});
