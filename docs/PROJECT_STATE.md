# Chess+ — project state

Last updated: 2026-12-17.

## 1. Project identity and selected Android configuration

- Project name: chess.com+.
- Russian application display name: Шахматы+.
- Package/application ID: com.games.chesscomplus.
- Programming language: Kotlin.
- UI technology: native Android Views with XML layouts.
- Template: XML Activity.
- Build scripts: Kotlin DSL.
- Gradle: 8.0.
- Android Gradle Plugin: 8.0.2.
- Kotlin Gradle Plugin: 1.8.20.
- JDK: 17.
- minSdk: 29 (Android 10).
- compileSdk: 33.
- targetSdk: 33.

The package identifier is a valid Java/Kotlin package name. The display name and project name may contain punctuation; the package cannot contain a plus sign.

## 2. Collaboration model

GitHub is the assistant's persistent project memory and documentation, not the user's local Android project workspace. The assistant prepares complete source/resource files and delivers them in the conversation. The user imports those files into the local IDE and builds/installs the app.

GitHub may hold reference snapshots, rules, tasks, file inventories and session state. A GitHub commit does not update the user's local device.

## 3. Current status

### Earlier Java/Groovy prototype (historical reference only)

The repository contains an earlier Java/Groovy prototype with:
- A dark-green main menu.
- Local two-player chess UI.
- A custom chessboard view.
- A preserved classic chess rules engine.
- Legacy AI and sound-player classes.
- Old orange-themed Activity and board implementation.

This prototype is historical reference material. It does not satisfy the newly selected Kotlin/XML configuration and must not be described as the current target project.

### New Kotlin/XML project

- [x] New project identity and Android configuration selected.
- [ ] Kotlin/XML project files prepared and delivered to the user.
- [ ] User imports the files into the local IDE.
- [ ] Gradle sync and debug build succeed.
- [ ] App installed and tested on phone/tablet.

No new Kotlin/XML source has been delivered yet. No build or device test has been performed for the new configuration.

## 4. Planned product structure

- Green-themed main menu.
- Local chess.
- Online mode.
- Mod selection.
- JoJo mod as the first planned mod.
- Chessboard and piece visuals inspired by the usability of established chess apps, implemented with original or appropriately licensed assets.
- User-provided/custom avatar can be integrated later.

## 5. Asset constraints

The user requested an app icon/avatar, sounds, chess pieces and related visual assets similar to Chess.com on Android. Do not copy proprietary Chess.com artwork, exact icon, sound files or other protected assets without permission. Prepare original assets that follow the broad visual direction, or use assets whose licenses allow the intended use. Deliver assets to the user as files.

## 6. Previous prototype repository contents

The repository still contains Java/Groovy files under app/src/main/java/com/games/chessplus/ and app/src/main/java/com/chessplus/game/, plus Groovy Gradle files and prior documentation. These are retained as historical reference. Do not mistake them for the new Kotlin/XML local project.

## 7. Verification status

- Selected configuration recorded: yes.
- Kotlin/XML files delivered: no.
- Gradle sync: not run.
- APK build: not run.
- Device test: not run.
