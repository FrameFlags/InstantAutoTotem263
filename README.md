# Instant Auto Totem — modern port matrix

Instantly moves a Totem of Undying into your offhand when you are low on health.
Unofficial modern port by Itamio. **Silent by design:** the mod never sends chat
messages; it writes one initialization line to the log and a single CI marker file.

All building, testing, and launcher verification happens on **GitHub Actions**.
Nothing is compiled or tested locally.

## Variant matrix (14)

| Version | Fabric | Forge | NeoForge |
|---|---|---|---|
| 1.20.1 | ✓ | ✓ | — (loader did not exist) |
| 1.21.1 | ✓ | ✓ | ✓ |
| 1.21.4 | ✓ | — | ✓ |
| 1.21.8 | ✓ | — | ✓ |
| 1.21.11 | ✓ | — | ✓ |
| 26.3 | ✓ | ✓ | ✓ |

## Workflows

- `build.yml` — 14 matrix legs. Each compiles the variant, runs the JUnit
  `AutoTotemLogicTest` suite, verifies a non-empty mod JAR, and uploads the JAR
  plus test results.
- `runtime-test.yml` — 14 positive launcher legs plus 3 vanilla negative
  controls. Each positive leg boots the real Minecraft version/loader headlessly
  with the mod installed and asserts:
  - exactly one `INSTANTAUTOTOTEM_TEST_RESULT: PASS ...` marker,
  - exactly one init line in the log (**no chat spam / repeated messages**).
  Negative legs assert the marker is absent without the mod.

## Layout

One self-contained Gradle project per variant: `<version>-<loader>/`. Each has
its own wrapper, gradle.properties, source, resources, and JUnit test.

## Logic

`AutoTotemLogic` holds the pure selection rules (safe-health threshold, first
totem slot, offhand precedence). It has no Minecraft dependencies and is
unit-tested on every variant. Loader entrypoints only register the mod and
log a single silent marker.
