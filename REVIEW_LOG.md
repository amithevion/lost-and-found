# Review log
What the agent got wrong in this assignment, how it was found and how it was fixed.

## 1 · Library versions that do not fit the SDK
- **Generated:** the newer Compose BOM `2026.11.01` together with `compileSdk = 37`.
- **Why wrong:** Compose 1.13 must be compiled against Android 37.1 or later, so the project did not build.
- **Found by:** the first `./gradlew assembleDebug`, which failed in the dependency check.
- **Fix:** Compose BOM `2026.09.00`, which works with `compileSdk = 37`.
- **Rule:** CLAUDE.md, Stack: build after every version change.

## 2 · Form errors that crash the screen
- **Generated:** `rememberSaveable { mutableStateOf(FormErrors()) }`, where `FormErrors` was a plain data class.
- **Why wrong:** a Bundle cannot hold it. New item and Edit item crashed with `IllegalArgumentException: ... cannot be saved`, although the build and all the unit tests passed.
- **Found by:** running the new, edit and delete flows in a simulated Android (Robolectric), outside this repo.
- **Fix:** `FormErrors` is `Serializable`, like `ItemForm`.
- **Rule:** CLAUDE.md, State rules: rememberSaveable holds only types a Bundle can hold.

## 3 · Code that was not taught in class
- **Generated:** `launchMode="singleTop"`, `Modifier.semantics` and function references such as `::finish`.
- **Why wrong:** the assignment asks for code the way it was taught, and we must be able to explain every line.
- **Found by:** searching the lectures for each API in the code.
- **Fix:** removed the first two, and replaced the references with lambdas.
- **Rule:** CLAUDE.md, Never: APIs that the lectures do not use, without asking first.

## 4 · Buttons that break a word in two
- **Generated:** three `FilledTonalButton`s in one row on Edit item, with their default padding.
- **Why wrong:** on a 320 dp phone and at font size 200% the buttons said "CANC / EL" and "DELET / E".
- **Found by:** screenshots of Edit item at 320 dp and at 200%.
- **Fix:** `ActionButton`, with `contentPadding` of 8 dp instead of the default.
- **Rule:** CLAUDE.md, UI rules: no word breaks at font size 200% or on a 320 dp phone.

## 5 · Screens that only resembled the wireframe
- **Generated:** the default Material look: turquoise round buttons, filled text fields and a top bar with no grey, no menu dots and no back arrow on the list.
- **Why wrong:** the assignment shows four screens, and ours looked different.
- **Found by:** comparing the screenshots with the wireframe.
- **Fix:** the wireframe's colours and text sizes are in `ui/theme/`, and the fields, buttons and top bar follow it.
- **Rule:** CLAUDE.md, UI rules: the wireframe decides the look.
