// priority: 0

/**
 * @file Items added by the pack itself.
 */
StartupEvents.registry('item', event => {
  // Trophy for the last page of the quest book. Decorative only: no recipe and no function.
  event.create('youngwilcy_star')
    .displayName('Youngwilcy Star')
    .maxStackSize(1)
    .rarity('epic')
    .glow(true)
    .fireResistant();
});
