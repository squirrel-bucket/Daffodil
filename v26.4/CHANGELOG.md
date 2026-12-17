# Daffodil Changelog

## Charged Glowstone — Minecraft 26.4

### Initial implementation
- Added Charged Glowstone blocks and dust, wire, repeaters, comparators, lamps, and standing and wall torches, with their registrations, models, textures, and item forms.
- Added vanilla-style drops, including Charged Glowstone Dust from the Charged Glowstone block and placed wire; wire, repeaters, and comparators can also be washed away by fluids.
- Added amber torch particles and power-sensitive wire coloring, fading from a dark unpowered brown to amber at full power.

### Circuit behavior
- Added an isolated Charged Glowstone signal network. Charged components do not cross-power their vanilla redstone counterparts, while ordinary controls such as levers can power Charged Glowstone circuits.
- Added mixed redstone/Charged Glowstone wire connections and layered dust placement. Right-clicking one dust onto the other creates perpendicular, independently powered paths in the same block space; ordinary unlayered wire behavior remains unchanged.
- Made the Charged Glowstone lamp respond only to charged-circuit signals, and improved wire connection updates, repeater/comparator compatibility, and upright torch placement.

### World generation and loot
- Added a 23% chance for Bastion Remnant Hoglin Stable chests to receive 1–3 Charged Glowstone blocks.
- Added Charged Glowstone to Nether Glowstone clusters: each cluster has a 50% chance to replace 0–6 central Glowstone blocks, without enlarging the cluster.

### Validation
- The `v26.4` GameTest server passed all 22 required tests after the world-generation changes.