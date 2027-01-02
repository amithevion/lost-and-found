# Lost & Found App
Android app, assignment 2. The spec is SPEC.md. Read it before you write code.

## Stack
Kotlin 2.x, Jetpack Compose, Material 3. One module: app.
Versions only in gradle/libs.versions.toml. Build after every version change.

## Commands
- `./gradlew assembleDebug`
- `./gradlew test`

## Screens
- One Activity per screen, opened with an explicit Intent. The assignment requires it.
- An Intent carries the item's id, never the item.
- The data is one in-memory ItemStore that the four Activities share.
- The Activity handles intents, results and the store. The screen composable gets values and lambdas.
- Never navigate or finish() in a composable body, only in event handlers.
- A double tap opens a screen only once.

## Kotlin rules
- No `!!`. Handle the null or change the type.
- Models are data classes. Closed sets of results are sealed.
- Errors are values, never swallowed.
- All changes to items go through ItemStore. Expose List, never MutableList.
- Never keep an Activity, Context or View in an object.

## UI rules
- The wireframe decides the look. Its colours live only in ui/theme/.
- Colours, type and shapes from MaterialTheme only. Spacing from MaterialTheme.spacing.
- Every string in resources, in English and Hebrew. Hebrew is in values-he, with the same copy in values-iw: with values-he alone, the words stayed in English on our emulators (Android 13 and 17).
- start/end, never left/right. Directional icons are autoMirrored.
- No fixed height on text. No word breaks at font size 200% or on a 320 dp phone.
- Size, clickable, then padding. Touch targets at least 48 dp.
- Small components, each with @ThemePreviews.

## State rules
- Say how long each value must live. Typed, picked or opened: rememberSaveable.
- rememberSaveable holds ids, never items. Only types a Bundle can hold: numbers, strings, enums, Parcelable, Serializable.
- Lazy lists have key = { it.id }.

## Never
- XML layouts, Fragments, AppCompat, Material 2
- hard-coded versions or strings
- Navigation library, ViewModel, Room, Firebase
- anything not in SPEC.md: libraries, permissions, features
- APIs that the lectures do not use, without asking first
- secrets, keys or local.properties in git

## Done means
- it builds, the tests pass and you ran it
- you listed every file you changed

## When unsure
Ask. Do not guess.
