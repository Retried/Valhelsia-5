// priority: 0

/**
 * @file Models for the cut posts that Every Compat adds without textures.
 *
 * These woods already have posts of their own, so Every Compat skips the plain Valhelsia Structures
 * post together with its texture. The cut posts still use that texture and would show up as missing.
 * They get the log textures of the wood instead.
 */

const CUT_POST_WOODS = {
  ad_astra: ['aeronos', 'strophar'],
  atmospheric: ['aspen', 'grimwood', 'kousa', 'laurel', 'morado', 'rosewood', 'yucca'],
  autumnity: ['maple'],
  darkerdepths: ['petrified'],
  environmental: ['cherry', 'pine', 'willow', 'wisteria'],
  quark: ['ancient', 'azalea', 'bamboo', 'blossom'],
  upgrade_aquatic: ['driftwood', 'river'],
  windswept: ['chestnut', 'holly']
};

const cutPostTextures = (mod, wood, prefix) => {
  if (mod == 'ad_astra') {
    // The mushroom stems have a single texture and no stripped version.
    return { post_side: `ad_astra:block/${wood}_stem`, post_end: `ad_astra:block/${wood}_stem` };
  }

  let log = `${mod}:block/${prefix}${wood}_${wood == 'bamboo' ? 'block' : 'log'}`;
  return {
    post_side: log,
    post_end: log == 'upgrade_aquatic:block/stripped_driftwood_log' ? 'upgrade_aquatic:block/driftwood_log_top_stripped' : `${log}_top`
  };
};

ClientEvents.highPriorityAssets(event => {
  Object.keys(CUT_POST_WOODS).forEach(mod => {
    CUT_POST_WOODS[mod].forEach(wood => {
      ['', 'stripped_'].forEach(prefix => {
        let textures = cutPostTextures(mod, wood, prefix);
        let name = `${prefix}${wood}_post`;

        ['', 'attached_'].forEach(attached => {
          // A cut post with all four parts uses the model of the full post.
          event.add(`everycomp:models/block/vs/${mod}/${attached}${name}`, {
            parent: `valhelsia_structures:block/${attached}post`,
            textures: textures
          });

          [1, 2, 3].forEach(part => {
            event.add(`everycomp:models/block/vs/${mod}/${attached}cut_${name}_${part}`, {
              parent: `valhelsia_structures:block/${attached}cut_post_${part}`,
              textures: textures
            });
          });
        });
      });
    });
  });
});
