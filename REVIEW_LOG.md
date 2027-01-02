# Review log
What the agent got wrong in this assignment, how it was found and how it was fixed.

## 1 · A double tap that opens the same item twice
- **Generated:** `onItemClick` called `startActivity` on every tap, and so did the + and Edit buttons.
- **Why wrong:** every tap opened one more copy of the screen: 30 quick taps opened up to 17. After an id change, Back led to an old copy that said "This item no longer exists."
- **Found by:** tapping an item many times on the emulator until the screen got stuck, then counting the open Activities.
- **Fix:** `isOpening` in `MainActivity` and `ItemDetailsActivity` ignores more taps until `onResume`.
- **Rule:** CLAUDE.md, Screens: a double tap opens a screen only once.

## 2 · Form errors that crash the screen
- **Generated:** `rememberSaveable { mutableStateOf(FormErrors()) }`, where `FormErrors` was a plain data class.
- **Why wrong:** a Bundle cannot hold it. New item and Edit item crashed with `IllegalArgumentException: ... cannot be saved`, although the build and all the unit tests passed.
- **Found by:** running the new, edit and delete flows in a simulated Android (Robolectric), outside this repo.
- **Fix:** `FormErrors` is `Serializable`, like `ItemForm`.
- **Rule:** CLAUDE.md, State rules: rememberSaveable holds only types a Bundle can hold.

## 3 · Hebrew that stayed in English
- **Generated:** the Hebrew strings only in `res/values-he`.
- **Why wrong:** the layout was mirrored, but every word stayed in English on the emulators we tested, Android 13 and 17.
- **Found by:** running the app on the emulator in Hebrew.
- **Fix:** the same strings are also in `res/values-iw` (`iw` is the old code for Hebrew). With this copy the words showed in Hebrew on both emulators.
- **Rule:** CLAUDE.md, UI rules: Hebrew is in values-he, with the same copy in values-iw.

## 4 · Library versions that do not fit the SDK
- **Generated:** the newer Compose BOM `2026.11.01` together with `compileSdk = 37`.
- **Why wrong:** Compose 1.13 must be compiled against Android 37.1 or later, so the project did not build.
- **Found by:** the first `./gradlew assembleDebug`, which failed in the dependency check.
- **Fix:** Compose BOM `2026.09.00`, which works with `compileSdk = 37`.
- **Rule:** CLAUDE.md, Stack: build after every version change.
