# Nvidium 0.3.1-forge.3.1

The [0.3.1-forge.3 release](https://github.com/Retried/nvidium/releases/tag/0.3.1-forge.3-mc1.19.2) with one class changed, `RenderPipeline`. License: LGPL-3.0 (`LICENSE.txt`).

It fixes water under ice (and other see-through blocks) that disappeared for one frame when a chunk loaded:

- `sectionManager.commitChanges()` now runs before the list of regions to sort is built. An upload resets the draw order on the graphics card, and the new order used to be computed one frame too late.
- A region that comes back into view is sorted again. It used to keep the order from before it left the screen.

`RenderPipeline.java` is the changed class, decompiled from the release, with SRG names. When the fork gets a release with this fix, point `mods/nvidium.pw.toml` at that release and delete this folder.
