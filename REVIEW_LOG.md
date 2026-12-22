# Review log
What the agent got wrong in this assignment, how it was found and how it was fixed.

## 1 · Library versions that do not fit the SDK
- **Generated:** the newer Compose BOM `2026.11.01` together with `compileSdk = 37`.
- **Why wrong:** Compose 1.13 must be compiled against Android 37.1 or later, so the project did not build.
- **Found by:** the first `./gradlew assembleDebug`, which failed in the dependency check.
- **Fix:** Compose BOM `2026.09.00`, which works with `compileSdk = 37`.
- **Rule:** build after every version change. The newest version is not always the one that fits.

## 2 · Form errors that crash the screen
- **Generated:** `rememberSaveable { mutableStateOf(FormErrors()) }`, where `FormErrors` was a plain data class.
- **Why wrong:** a Bundle cannot hold it. New item and Edit item crashed with `IllegalArgumentException: ... cannot be saved`, although the build and all the unit tests passed.
- **Found by:** running the new, edit and delete flows in a simulated Android (Robolectric), outside this repo.
- **Fix:** `FormErrors` is `Serializable`, like `ItemForm`.
- **Rule:** CLAUDE.md, State rules: rememberSaveable holds only types a Bundle can hold.

## 3 · Hebrew that never shows
- **Generated:** the Hebrew strings in `res/values-he`.
- **Why wrong:** Android looks Hebrew up by its old code, `iw`. The layout was mirrored, but every word stayed in English.
- **Found by:** a screenshot of the list in Hebrew, and then the `LocaleFolder` warning of `./gradlew lintDebug`.
- **Fix:** the folder is `res/values-iw`. The same screenshot now shows Hebrew.
- **Rule:** CLAUDE.md, UI rules: Hebrew strings are in `values-iw`.

## 4 · Code that was not taught in class
- **Generated:** `launchMode="singleTop"`, `Modifier.semantics` and function references such as `::finish`.
- **Why wrong:** the assignment asks for code the way it was taught, and we must be able to explain every line.
- **Found by:** searching the lectures for each API in the code.
- **Fix:** removed the first two, and replaced the references with lambdas.
- **Rule:** CLAUDE.md, Never: APIs that the lectures do not use, without asking first.
