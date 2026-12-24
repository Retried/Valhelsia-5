// priority: 0

/**
 * @file Tells the player when more memory is allocated than this pack should use.
 *
 * The lower limit is handled by Valhelsia Tweaks (config/valhelsia_tweaks-client.toml).
 * It has no upper limit, so that one is checked here.
 */

const $ValhelsiaTweaks = Java.loadClass('net.valhelsia.valhelsia_tweaks.ValhelsiaTweaks');

const MAX_MEMORY_GB = 10;

ClientEvents.loggedIn(event => {
  const memory = $ValhelsiaTweaks.memory;

  if (memory > MAX_MEMORY_GB) {
    event.player.tell(Text.translate('valhelsia.chat.too_much_memory', memory.toFixed(1), String(MAX_MEMORY_GB)).yellow());
  }
});
