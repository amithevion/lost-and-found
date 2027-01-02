# Lost & Found App

A simple lost and found board for Android, built with Kotlin and Jetpack Compose.
Assignment 2 in Mobile Application Development, Colman College, by Amit and Lihi.

**Screen recording:** [2.5 minute demo](https://drive.google.com/file/d/1itMe6lt6pRHfEpvKcDvu114G0d2T-VKS/view)

## Screens
- **Items list:** every item, with a checkbox for its returned status.
- **New item:** report an item.
- **Item details:** all the fields of one item.
- **Edit item:** change any field, including the id, or delete the item.

The data is kept in memory only, so it is gone when the app closes.

## How to run
You need a recent Android Studio, Android SDK 37, and an emulator or phone with Android 13 (API 33) or newer.

1. Clone this repo and open the folder in Android Studio.
2. Wait for the Gradle sync to finish.
3. Choose a device and press Run.

From a terminal:

```bash
./gradlew assembleDebug   # build the app
./gradlew installDebug    # install it on a running device
./gradlew test            # run the unit tests
```

## Project files
- [SPEC.md](SPEC.md): what we built.
- [CLAUDE.md](CLAUDE.md): the rules for the AI agent.
- [REVIEW_LOG.md](REVIEW_LOG.md): what the agent got wrong.
