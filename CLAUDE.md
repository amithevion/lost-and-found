# Lost & Found App
Android app, assignment 2. The spec is SPEC.md. Read it before you write code.

## Stack
Kotlin, Jetpack Compose, Material 3. One module: app.
Versions only in gradle/libs.versions.toml.

## Commands
- `./gradlew assembleDebug`
- `./gradlew test`

## Screens
- One Activity per screen, opened with an explicit Intent. The assignment requires it.
- An Intent carries the item's id, never the item.
- The Activity handles intents, results and the store. The screen composable gets values and lambdas.
- Never navigate or finish() in a composable body, only in event handlers.

## Kotlin rules
- No `!!`. Handle the null or change the type.
- Models are data classes. Closed sets of results are sealed.
- Errors are values, never swallowed.
- All changes to items go through ItemStore. Expose List, never MutableList.
- Never keep an Activity, Context or View in an object.

## UI rules
- Colours, type and shapes from MaterialTheme. Spacing from MaterialTheme.spacing.
- Every string in resources, in English and Hebrew.
- start/end, never left/right. Directional icons are autoMirrored.
- No fixed height on text. Touch targets at least 48 dp.
- Every component has @ThemePreviews.

## State rules
- Typed, picked or opened: rememberSaveable. Otherwise remember.
- Lazy lists have key = { it.id }.

## Never
- XML layouts, Fragments, AppCompat, Material 2
- Navigation library, ViewModel, Room, Firebase
- permissions, or anything else that is not in SPEC.md
- secrets, keys or local.properties in git

## When unsure
Ask. Do not guess.
