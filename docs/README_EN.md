# GTOFast Development Notes

The current mod version is 2.0, targeting Minecraft 1.20.1 and GTOCore 0.5.6-beta.

## Recipe timing

GTCEu 26.7.3 `RecipeLogic.setupRecipe` assigns the modified recipe duration after machine modifiers and successful input handling. `RecipeLogicMixin` scales the active logic duration on successful return. It leaves shared recipe definitions and recipe objects unchanged, allowing GTOHJS to register, derive, and validate recipe durations independently. Machines exposing the enabled GTOLib `IOverclockConfigMachine` interface retain their own duration. GTOHJS-registered machines are also excluded because some machine modifiers explicitly set their own durations. Recognized generator types and energy-producing recipes are excluded. GTOHJS recipes are still eligible on other machines.

Vanilla furnace-family blocks scale the result of `AbstractFurnaceBlockEntity.getTotalCookTime`; campfires scale the cooking-time argument of `CampfireBlockEntity.placeFood`. The mixin selectors include both the official development method names and the 1.20.1 Forge SRG names. The recipe definitions remain unchanged, including when datapacks reload or a GT recipe type proxies a vanilla recipe. Existing in-progress jobs retain their saved duration.

`durationFactor` defaults to 1.0. Non-finite values use 1.0, values at or below zero select one tick, and positive results are truncated and clamped to at least one tick.

## GTOCutCorners

The optional compatibility blocker attempts to disable that mod's independent global recipe patches before its server-start hook. GTOCutCorners remains responsible for its own machine-specific modifiers. The old standalone patcher, scanner, and optional machine-modifier mixins remain in the working tree as pre-existing work but are excluded from compilation and the production JAR.

## Build and verification

Use Java 21 with network access and run `./gradlew clean build`. Supply the GTCEu 26.7.3, GTOLib 26.7.4, GTOCore 0.5.6-beta, and supporting mod JARs in `libs`. Compilation targets Java 17 bytecode for the Forge Mixin compatibility level. The production JAR declares `MixinConfigs` in its manifest.

Compilation and bytecode inspection do not establish client or server runtime acceptance. Validate both mods together in the target pack, including GTOHJS recipe registration and configured overclock machines.
