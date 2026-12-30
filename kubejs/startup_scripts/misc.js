// priority: 90
//   __   ___   _    _  _ ___ _    ___ ___   _       ____ 
//   \ \ / /_\ | |  | || | __| |  / __|_ _| /_\     | ___|
//    \ V / _ \| |__| __ | _|| |__\__ \| | / _ \    |___ \
//     \_/_/ \_\____|_||_|___|____|___/___/_/ \_\   |____/
//

/**
 * @file Misc startup script contents.
 * 
 * @copyright Valhelsia Inc 2023-2024
 */

// Shown in tooltips as the source of the pack's own content. tools/set-name.py changes it.
const PACK_NAME = "Youngwilcy ModPack";

Platform.getInfo('valhelsia').name = PACK_NAME;
Platform.mods.kubejs.name = PACK_NAME;

// Better names for some mods. An error in a startup script stops the game, so skip the mods that are not installed.
const MOD_NAMES = {
  abnormals_delight: 'Abnormals\' Delight',
  galospheric_delight: 'Galospheric Delight',
};

Object.keys(MOD_NAMES).forEach(id => {
  if (Platform.isLoaded(id)) {
    Platform.mods[id].name = MOD_NAMES[id];
  }
});
