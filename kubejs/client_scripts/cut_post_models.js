// priority: 0

/**
 * @file Models for the Ad Astra posts that Every Compat adds without textures.
 *
 * Every Compat cannot find the side and top texture of the mushroom stems, because they have a single one.
 */

const AD_ASTRA_STEMS = ['aeronos', 'strophar'];

ClientEvents.highPriorityAssets(event => {
  AD_ASTRA_STEMS.forEach(wood => {
    let texture = `ad_astra:block/${wood}_stem`;
    let textures = { post_side: texture, post_end: texture };

    ['', 'attached_'].forEach(attached => {
      // A cut post with all four parts uses the model of the full post.
      event.add(`everycomp:models/block/vs/ad_astra/${attached}${wood}_post`, {
        parent: `valhelsia_structures:block/${attached}post`,
        textures: textures
      });

      [1, 2, 3].forEach(part => {
        event.add(`everycomp:models/block/vs/ad_astra/${attached}cut_${wood}_post_${part}`, {
          parent: `valhelsia_structures:block/${attached}cut_post_${part}`,
          textures: textures
        });
      });
    });
  });
});
