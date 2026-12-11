# GTOFast Project Index

Index date: 2026-08-24

| Category | Path | Description |
| --- | --- | --- |
| Project metadata | `build.gradle`, `gradle.properties`, `settings.gradle` | ForgeGradle, Java toolchain, dependency, and version settings |
| Mod entrypoint | `src/main/java/com/gtofast/GTOFast.java` | Configuration load and Forge lifecycle handlers |
| CutCorners guard | `src/main/java/com/gtofast/GTOCutCornersBlocker.java` | Disables GTOCutCorners acceleration lifecycle before server start |
| GT timing | `src/main/java/com/gtofast/mixin/RecipeLogicMixin.java` | Applies the configured factor to eligible active machine logic after setup |
| Cooking timing | `src/main/java/com/gtofast/mixin/FurnaceCookingMixin.java`, `src/main/java/com/gtofast/mixin/CampfireCookingMixin.java` | Scale furnace-family and campfire processing durations |
| Previous implementation | `src/main/java/com/gtofast/Patcher.java`, `OverclockCorrector.java`, `Utils.java` | Preserved pre-existing work excluded from compilation and the production JAR |
| Previous optional mixins | `src/main/java/com/gtofast/mixin/GTOCEasyBoxModifierMixin.java`, `NotHardBoxMachineMixin.java` | Preserved pre-existing work excluded from compilation and the production JAR |
| Configuration | `src/main/java/com/gtofast/config/GTOFastConfig.java` | Reads `config/gtofast.json` |
| Mod metadata | `src/main/resources/META-INF/mods.toml` | Forge metadata and load ordering |
| Mixin metadata | `src/main/resources/gtofast.mixins.json` | Mixin declaration |
| Existing user documentation | `README.md` | Chinese feature, configuration, and build overview |
| Development documentation | `docs/README_EN.md` | English architecture and compatibility contract |

## Governing documents read

- Workspace and project agent guides were consulted before development.

## External implementation evidence

The following read-only GTOCutCorners files were inspected for the acceleration lifecycle and must remain unmodified:

- `Required-development-files--Global/GregTech-Odyssey-file-from-public/GTOCutCorners-master/gradle.properties`
- `Required-development-files--Global/GregTech-Odyssey-file-from-public/GTOCutCorners-master/README.md`
- `Required-development-files--Global/GregTech-Odyssey-file-from-public/GTOCutCorners-master/src/main/java/com/gtocutcorners/GTOCutCorners.java`
- `Required-development-files--Global/GregTech-Odyssey-file-from-public/GTOCutCorners-master/src/main/java/com/gtocutcorners/GTOConfig.java`
- `Required-development-files--Global/GregTech-Odyssey-file-from-public/GTOCutCorners-master/src/main/java/com/gtocutcorners/mixin/RecipeManagerMixin.java`
- `Required-development-files--Global/GregTech-Odyssey-file-from-public/GTOCutCorners-master/src/main/java/com/gtocutcorners/mixin/ManaPoolBlockEntityMixin.java`
- `Required-development-files--Global/GregTech-Odyssey-file-from-public/GTOCutCorners-master/src/main/java/com/gtocutcorners/multiblock/GTOCEasyBoxModifier.java`
- `Required-development-files--Global/GregTech-Odyssey-file-from-public/GTOCutCorners-master/src/main/java/com/gtocutcorners/multiblock/GTOCMultiblocks.java`
- `Required-development-files--Global/GregTech-Odyssey-file-from-public/GTOCutCorners-master/src/main/java/com/gtocutcorners/multiblock/NotHardBoxMachine.java`
- `Required-development-files--Global/GregTech-Odyssey-file-from-public/GTOCutCorners-master/src/main/java/com/gtocutcorners/multiblock/StoneFurnaceMachine.java`
- `Required-development-files--Global/GregTech-Odyssey-file-from-public/GTOCutCorners-master/src/main/resources/gtocutcorners.mixins.json`
- `Required-development-files--Global/GregTech-Odyssey-file-from-public/GTOCutCorners-master/src/main/resources/META-INF/coremods.json`
- `Required-development-files--Global/GregTech-Odyssey-file-from-public/GTOCutCorners-master/src/main/resources/coremods/gtocutcorners_gto_window.js`
- `Required-development-files--Global/GregTech-Odyssey-file-from-public/GTOCutCorners-master/src/main/native/jvmti_patch.c`
- `Required-development-files--Global/GregTech-Odyssey-file-from-public/GTOCutCorners-master/src/main/native/patcher.c`

The source discovery search covered the complete GTOCutCorners project tree; only the files above were used as implementation evidence.
