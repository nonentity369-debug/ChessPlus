# Chess+ — project state

Last updated: 2026-12-17.

## Project identity and Android configuration

- Project/repository name: `Chess+`.
- Russian app display name: `Шахматы+`.
- Package / application ID: `com.games.chessplus`.
- Main implementation language: Java.
- Native template choice: Native Project → No Activity; the launcher Activity is created manually in source.
- Android UI: native Android Views and a custom-drawn chessboard View; no Compose.
- Build script: Groovy DSL.
- Android Gradle Plugin: 8.13.0.
- Gradle distribution: 8.13.
- JDK: 17.
- compileSdk: 36.
- targetSdk: 35.
- minSdk: 23 (Android 6.0).
- Version: 1.0 / versionCode 1.

AGP 8.13.0 requires Gradle 8.13 and JDK 17. See Android's official AGP release notes.

## Current implementation

### Implemented in checked-in source
- Native Android launcher Activity and dark-green menu.
- Russian app label Шахматы+.
- Main menu entries: local game, online, mods.
- Local two-player chess on one device.
- Custom-drawn 8×8 board with green/cream squares and chess piece glyphs.
- Selection of pieces and legal move hints.
- Highlighting for the selected square and previous move.
- Chess rules engine reused from the preserved `com.chessplus.game.ChessGame` source:
  - legal moves and check safety,
  - castling,
  - en passant,
  - all four promotion choices,
  - checkmate and stalemate,
  - insufficient-material draw,
  - 75-move draw and fivefold repetition.
- Undo and restart controls.
- Online and Mods menu destinations explain that their systems are planned and not yet connected.

### Not implemented yet
- Actual online/network multiplayer or server matchmaking.
- Mod engine and mod selection/installation.
- JoJo mod mechanics.
- AI opponent in the new green UI.
- Custom user avatar integration.
- Full move list, clocks, settings and sound preferences.

## Preserved legacy implementation

The original `app/src/main/java/com/chessplus/game/` Java files remain intact. They include the earlier orange-themed UI, board renderer, AI, sound player and chess engine. They were not deleted merely because the new green interface is now the launcher. The new app imports and uses the existing `com.chessplus.game.ChessGame` engine.

## Build status

Build files have now been added:
- `settings.gradle`
- root `build.gradle`
- `app/build.gradle`
- `gradle.properties`
- `gradle/wrapper/gradle-wrapper.properties`

The wrapper properties specify Gradle 8.13. The wrapper scripts and wrapper JAR are not included yet; AndroidIDE/Gradle installation must supply the wrapper or run the configured Gradle version. No actual Android build or device test has been executed in this session. Do not claim that APK compilation has passed until it is run.

## Visual direction

The new interface uses dark forest green, mid-green panels, cream/green chess squares and light/dark pieces. The user's own avatar is intentionally not included; the user will supply it later.
