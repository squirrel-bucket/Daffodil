---
sessionId: session-261204-190152-igng
---

# Requirements

### Goal
Generate small custom coral formations in sufficiently deep, broad lava pools in `v26.4`, using a testable detector to reject shallow pools and narrow lava columns.

### Scope
- Keep the existing detector and regression checks, then add a custom coral world-generation feature and schedule it across Nether biomes.
- Do not change `v1.20.1` or existing coral survival behavior.
- Extend the `v26.4` custom coral forms to support water alongside their existing lava behavior, keep them out of vanilla Overworld coral reef generation, and allow mixed-family support plus side-fan placement in Nether reefs.

# Technical Design

### Current Implementation
- `core/customBlocks/LavaCoralSupport.java` checks adjacent lava to keep placed coral alive; it does not inspect pool depth or footprint.
- `core/ChargedGlowstoneWorldgen.java` is an existing example of isolating worldgen logic in a helper.
- `gametest/CoralRegistrationRegressionTest.java` already tests coral behavior and is registered by `Daffodil.java`.
- `worldgen/ModFeatures.java` declares a Plum Tree `ResourceKey`; it does not register a custom feature.

### Proposed Changes
Add `worldgen/LavaPoolDetector.java` as a read-only helper accepting a `BlockGetter`, candidate X/Z, and bounded Y range. Detect a contiguous lava column above a solid floor, then require a minimum depth and enough adjacent horizontal columns with similarly positioned floors. Return an optional result containing the floor `BlockPos` and depth.

Use adjustable prototype thresholds of five lava blocks, two qualifying neighbors among the four horizontal neighbors, and a maximum two-block floor-height difference. These values are initial tuning parameters, not fixed requirements.

Add a custom feature that samples candidate locations, uses the detector, and places one small formation from the existing lava-living coral blocks on a qualifying pool floor. Register its configured/placed feature and schedule attempts in Nether biomes through the project's 26.4 worldgen conventions.

# Testing

### Validation Approach
`CoralRegistrationRegressionTest.java` already covers detector fixtures built using `Blocks.BASALT` floors and `Blocks.LAVA` columns. Extend regression coverage to verify the feature places custom coral only at qualifying pool sites, and verify feature/biome registration and resource loading. Keep test positions relative for `GameTestHelper.setBlock`, converting candidate positions to absolute coordinates where needed.

# Delivery Steps

### ✓ Step 1: Implement the bounded lava-pool detector
`LavaPoolDetector` returns a floor and depth only for a sufficiently deep, broad lava column over solid support.
- Add `v26.4/src/main/java/com/squirrelbucket/daffodil/worldgen/LavaPoolDetector.java` using `BlockGetter` and `FluidTags.LAVA`.
- Scan for the top of a contiguous lava column within caller-supplied Y bounds; reject incomplete scans, insufficient depth, and columns without a sturdy floor.
- Check the four horizontal neighbor columns and require the configured minimum neighbor count and floor-height tolerance.
- Return an optional result containing an immutable floor position and the measured depth; keep thresholds as named constants for later tuning.

### ✓ Step 2: Add GameTest coverage for pool qualification
`CoralRegistrationRegressionTest` verifies the detector accepts a representative deep pool and rejects shallow or narrow lava formations.
- Add a small fixture helper that lays basalt at the floor and fills the requested number of blocks above it with lava.
- Test a five-deep center column with qualifying cardinal neighbors and assert the returned floor and depth.
- Test a deep isolated column and a broad three-deep pool as negative cases.
- Run `compileJava` and `runGameTestServer`; leave existing coral behavior and worldgen scheduling unchanged.

### ✓ Step 3: Implement the lava-coral generation feature
The custom feature uses `LavaPoolDetector` to place a compact formation made from existing lava-living coral blocks on a qualifying pool floor.
- Inspect the resolved 26.4 feature-registration, configured-feature, and GameTest APIs before choosing the registration pattern.
- Add the feature and register it without changing coral survival behavior.
- Cover placement on valid deep pools and rejection of shallow or narrow fixtures.

### ✓ Step 4: Schedule and validate Nether generation
The placed feature is scheduled in Nether biomes, where feature logic—not biome identity—selects eligible lava pools.
- Add configured/placed-feature data and a biome modifier using the 26.4 resource format.
- Run `compileJava` and `runGameTestServer`; check resource decoding and verify feature scheduling across Nether biomes.
- Leave `v1.20.1` and unrelated worldgen unchanged.

### ✓ Step 5: Lava-log generated coral plants and fans
Custom coral plants and fans generated in lava pools retain a lava fluid state instead of becoming waterlogged.
- Add lava logging to live coral plants, floor fans, and wall fans without changing their lava-based survival rules.
- Ensure the reef feature places these forms with their lava-logged state.
- Extend coral GameTests to verify lava logging and the generated state, then run `compileJava` and `runGameTestServer`.

### ✓ Step 6: Generate fuller coral formations
Each successful reef placement creates a visibly fuller, connected multi-block coral plant rather than one or two isolated coral blocks.
- Expand the feature into a multi-block branching formation using its registered live coral blocks, plants, and fans.
- Make branch placement deterministic enough for regression testing while retaining randomized family/shape variation.
- Extend the coral GameTest to assert a minimum number of generated coral blocks/plants and fans in a valid pool; run `compileJava` and `runGameTestServer`.

### ✓ Step 7: Match vanilla coral shapes and generate reefs in clusters
Lava coral reefs use Minecraft's native coral-tree and coral-claw generation algorithms, grouped within qualifying lava pools rather than appearing as isolated custom branch shapes.
- Inspect the resolved 26.4 vanilla coral feature implementations and data configuration to identify their shape algorithms and configurable block states.
- Replace the bespoke trunk-and-branch shape with native coral-tree/claw placement using Daffodil's lava-living blocks, plants, and fans while retaining lava-pool validation and lava logging.
- Tune attempts/placement around a pool so a successful site can yield a natural cluster without extending beyond valid lava.
- Extend GameTests to verify both native shape families and clustered placements, then run `compileJava` and `runGameTestServer`.

### ✓ Step 8: Make Nether coral reefs sparser and keep them below the lava surface
Reduce reef frequency substantially and ensure every generated reef stays submerged beneath the top of its lava pool.
- Lower the placed-feature rarity from the current rate to a clearly sparser rate.
- Restrict native coral shapes and added plants/fans so the uppermost reef blocks remain at least one lava block below the pool surface.
- Extend GameTests to verify the surface clearance and sparse placement configuration, then run `compileJava` and `runGameTestServer`.

### ✓ Step 9: Add sparse live fire lilies on exposed reef bands
Successful Nether reef placements may add a small number of live fire lilies on nearby exposed Netherrack; dead fire lilies never generate naturally.
- Inspect the current reef feature, fire lily block classes/registrations, and coral GameTests before adding placement logic.
- Add low-frequency placement on valid exposed Netherrack near the generated reef, avoiding lava-covered positions and supporting blocks that are not Netherrack.
- Place only the registered live orange and coral fire lily variants; do not include the dead fire lily.
- Extend GameTests to cover valid exposed placement, rejection of submerged/unsupported sites, and the absence of dead lilies; run `compileJava` and `runGameTestServer`.

### ✓ Step 10: Make all Fire Lily variants lava-loggable
The Coral, Orange, and Dead Fire Lilies can retain lava in their block space.
- Inspect the Fire Lily block implementation and existing coral lava-logging patterns.
- Add lava-logged state, fluid behavior, and placement handling for all three variants without changing generation eligibility.
- Extend GameTests to verify lava logging for all three variants and retain their existing placement/survival behavior; run `compileJava` and `runGameTestServer`.

### ✓ Step 11: Allow Fire Lilies on Soul Sand and Soul Soil
All Fire Lily variants can be placed on Netherrack, Soul Sand, or Soul Soil, and reef generation may select those exposed support blocks.
- Extend the shared Fire Lily support rule and the reef feature's candidate filter to Soul Sand and Soul Soil.
- Add regression coverage for placement and generation on both support blocks while retaining rejection of unsupported blocks.
- Run `compileJava` and `runGameTestServer`.

### ✓ Step 12: Make custom coral dual-fluid loggable
Custom live coral plants and fans retain their existing lava behavior and can also be waterlogged like vanilla coral.
- Inspect the coral fluid-logging classes, registrations, and blockstate definitions to identify all live coral forms and avoid changing dead coral behavior unnecessarily.
- Ensure mutually exclusive placement, fluid-state, update, and bucket handling for water and lava.
- Extend GameTests for waterlogging and retained lava logging across live coral plants, floor fans, and wall fans; run `compileJava` and `runGameTestServer`.

### ✓ Step 13: Keep custom coral out of Overworld coral reefs
Vanilla Overworld coral reef generation continues to select only vanilla coral blocks; Daffodil coral remains Nether-feature-only unless placed by a player.
- Trace why custom coral appears in vanilla reef generation and inspect any custom coral feature selectors or vanilla feature modifications.
- Remove custom coral plants and fans from vanilla underwater-growth selection without disabling vanilla coral or the custom Nether reef feature.
- Add regression coverage for the vanilla reef selection and confirm Nether custom reef generation still selects Daffodil coral; run `compileJava` and `runGameTestServer`.

### ✓ Step 14: Add mixed-family support and Nether side fans
All custom coral plants and fans can attach to any custom coral block, and Nether reef generation adds coral fans to exposed sides of the generated structures.
- Update the custom coral support rule so it accepts any registered Daffodil live coral block, regardless of family, while preserving lava/water survival behavior.
- Add deterministic side-fan placement to the Nether reef feature, using valid block orientations and the shared mixed-family support rule.
- Extend GameTests to verify cross-family floor/wall-fan support and generated side fans; run `compileJava` and `runGameTestServer`.

### ✓ Step 15: Exclude every custom coral from Overworld reefs and make coral/conduit fireproof
Custom coral blocks must not enter vanilla Overworld coral reefs, and all custom coral variants plus the Blackened Conduit must not burn in fire or lava.
- Trace vanilla reef selection and make sure all custom coral blocks, plants, fans, and dead variants are excluded without removing vanilla coral or changing Nether reef generation.
- Inspect block registrations and NeoForge flammability configuration; ensure every custom coral form and Blackened Conduit resists fire/lava burning.
- Extend regression coverage for Overworld reef exclusion and fire/lava resistance; run `compileJava` and `runGameTestServer`.

### ✓ Step 16: Give live Fire Lilies coral-style decay on Soul Sand and Soul Soil
Orange and Coral Fire Lilies placed on Soul Sand or Soul Soil remain initially placeable, then convert to the Dead Fire Lily at the same pace as unsupported vanilla coral; Nether reef generation never selects those supports.
- Match the resolved 26.4 coral survival tick cadence rather than removing the lily immediately or using an unrelated delay.
- Restrict the delayed conversion to the Orange and Coral variants; the Dead Fire Lily remains dead.
- Keep Soul Sand and Soul Soil valid for manual placement, but exclude them from natural Fire Lily candidate selection.
- Extend regression coverage for delayed conversion and natural-generation rejection; run `compileJava` and `runGameTestServer`.