---
sessionId: session-261204-190152-igng
---

# Requirements

### Goal
Make only Permafrost armor-trim pixels render emissively when armor is worn by an entity; keep the rest of the armor normally lit.

### Scope
- Include worn armor on entities.
- Exclude inventory icons and GUI armor previews for now.
- This is visual emissive rendering only; it will not illuminate nearby blocks.

# Technical Design

### Current Implementation
- `data/daffodil/trim_material/permafrost.json` defines the Permafrost trim material and `daffodil:trim/permafrost` palette. `ModItems.PERMAFROST_SHARD` in `core/ModItems.java` provides that material.
- `daffodil.mixins.json` registers client-only rendering Mixins. `mixin/ShulkerRendererMixin.java` is an existing example of a client Mixin modifying entity render behavior.
- There is no armor-trim rendering hook in the mod. The item atlas at `assets/minecraft/atlases/items.json` currently serves the Mint Green cushion sprite and is not part of this worn-armor-only change.

### Key Decisions
- Restrict detection to the Permafrost trim material identifier so vanilla and other custom trim materials keep vanilla lighting.
- Add a softer emissive trim pass in the entity armor rendering path, using packed light `0x00800080` while preserving the regular shaded armor and trim passes. Do not add item-icon rendering or dynamic-light support.

### Proposed Changes
Add a client-side helper to identify Permafrost trim layers and a client Mixin, registered under the `client` list in `daffodil.mixins.json`, at the 26.3 entity armor renderer's trim-submission point. The exact vanilla target and injection signature must be confirmed against the resolved 26.3 sources during implementation. Submit the trim geometry with softer emissive light coordinates (`0x00800080`) only for Permafrost; let the existing pass continue unchanged for every other material.

```mermaid
graph LR
A[Entity armor render] --> B[Trim material check]
B -->|Permafrost| C[Softer emissive trim pass]
B -->|Other material| D[Vanilla lighting]
A --> E[Normally shaded armor]
```

### Risks
The 26.3 equipment rendering pipeline differs from older armor-layer APIs. The injection must target the trim layer itself—not the whole armor model—and retain the existing texture, overlay, and render ordering.

# Testing

### Validation Approach
- Add an automated regression check for Permafrost material detection and ensure non-Permafrost materials do not request the emissive pass.
- Compile and launch the 26.3 client to verify the client Mixin applies without startup errors.
- Check that the normal armor pass remains present and that the emissive path uses the softer `0x00800080` packed light coordinates; visual confirmation in-game is still needed to judge final appearance.

# Delivery Steps

### ✓ Step 1: Add Permafrost trim detection to the entity armor render path
The client armor renderer can identify Permafrost trim layers without changing vanilla trim selection.
- Confirm the 26.3 equipment-renderer trim submission method and signature from the resolved Minecraft sources.
- Add a client-side helper that matches the Permafrost trim material identifier defined by `data/daffodil/trim_material/permafrost.json`.
- Add and register a client Mixin in `daffodil.mixins.json` that reaches the entity armor trim submission point.
- Add regression coverage proving Permafrost matches while vanilla and other trim materials do not.

### ✓ Step 2: Render only worn Permafrost trim with softer emissive lighting
Worn Permafrost trim is softly emissive while armor and other trim materials retain their normal lighting.
- Submit the Permafrost trim geometry with `0x00800080` light coordinates while preserving its existing palette, texture, overlay, and render ordering.
- Keep the ordinary shaded armor pass intact so only the trim appears emissive.
- Compile and launch the client to confirm the Mixin applies cleanly; inspect logs for rendering or resource errors and visually verify the worn armor in-game.