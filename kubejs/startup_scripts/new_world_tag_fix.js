// priority: 0

/**
 * @file Prevents a crash when creating a new world ("Empty array?" from Immersive Engineering).
 *
 * Creating a world loads the server scripts a second time without reloading the recipes, so KubeJS
 * keeps resolving item tags through its own tag context. Valkyrien Sails 0.3.2 loads a tag folder
 * once the server has started, which resets that context to an empty one, and every ingredient that
 * uses a tag then turns up empty.
 *
 * This points the context back at the loaded game tags. Valkyrien Sails listens through Architectury,
 * which uses the HIGH priority and is registered before this script. ForgeEvents.onEvent() would run
 * too late, because it has no priority and other mods already resolve ingredients before it.
 *
 * It can be removed once Valkyrien Sails no longer uses TagLoader on server start.
 */

const $MinecraftForge = Java.loadClass('net.minecraftforge.common.MinecraftForge');
const $EventPriority = Java.loadClass('net.minecraftforge.eventbus.api.EventPriority');
const $ServerStartedEvent = Java.loadClass('net.minecraftforge.event.server.ServerStartedEvent');
const $TagContext = Java.loadClass('dev.latvian.mods.kubejs.item.ingredient.TagContext');

StartupEvents.init(() => {
  $MinecraftForge.EVENT_BUS.addListener($EventPriority.HIGH, false, $ServerStartedEvent, event => {
    $TagContext.INSTANCE.setValue($TagContext.usingRegistry(event.server.registryAccess()));
  });
});
