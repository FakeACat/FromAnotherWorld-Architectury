# Art for The Thing mod

Everything in the mod right now is a **placeholder**: flat-coloured blocks so the code can be built and tested. You make the real art. This folder is your workspace.

## What's here

- `original-from-another-world/` holds the models (`geo/`), animations (`animations/`) and textures (`textures/`) from FakeACat's original From Another World mod. Open any `.geo.json` file in Blockbench to study it, reuse it or remix it.
- The mod's live art files are in `src/main/resources/assets/thething/`. That's where your finished work goes.

## Working in Blockbench

1. Install the **AzureLib Animator** (or GeckoLib Animator) plugin in Blockbench, from File > Plugins. The mod plays models in that format.
2. Make a new "AzureLib Animated Model" (or open an existing `.geo.json`).
3. Export to these paths, keeping the same file names so the mod picks them up with no code changes:

| What | Where it goes |
|---|---|
| Model | `src/main/resources/assets/thething/geo/entity/<name>.geo.json` |
| Texture | `src/main/resources/assets/thething/textures/entity/<name>.png` |
| Animations | `src/main/resources/assets/thething/animations/entity/<name>.animation.json` |

Keep your `.bbmodel` project files in `art/blockbench/` so they stay with the mod.

## Rules the code relies on

These are the only things the code cares about. Everything else (shape, size, style, number of cubes) is up to you.

### Thing (`thing`)

- Bones named `root`, `body`, `head`, `right_arm`, `left_arm`, `right_leg`, `left_leg`. Extra bones are fine.
- Animations named `idle` and `walk`.

As new features arrive (assimilation, burst-out growths), I'll add their required bone and animation names to this list.
