# Chess+ / Шахматы+

Native Android chess project. The Android app is displayed in Russian as **Шахматы+**.

## Project setup

- Project name: `Chess+`
- Application label: `Шахматы+`
- Package/application ID: `com.games.chessplus`
- Language: Java
- UI: native Android Views + custom chessboard View
- Template: Native Project → No Activity (launcher Activity added manually)
- Build scripts: Groovy DSL
- Android Gradle Plugin: 8.13.0
- Gradle: 8.13
- JDK: 17
- minSdk: 23
- compileSdk: 36
- targetSdk: 35

## Current functionality

- Dark-green main menu.
- Local two-player chess on one device.
- Custom 8×8 board with green/cream squares.
- Legal move highlighting and selected-square highlighting.
- Promotion, castling, en passant, check/checkmate/stalemate and draw handling through the preserved chess engine.
- Undo and restart.
- Online and Mods menu entries are present but their actual systems are not implemented yet.

## Documentation

- [Rules](docs/RULES.md)
- [Project state](docs/PROJECT_STATE.md)
- [File tree](docs/FILE_TREE.md)
- [Tasks and known gaps](docs/TASKS.md)
- [Development rules](docs/DEVELOPMENT_RULES.md)
- [Sound credits](SOUND_CREDITS.md)

## Build caveat

Gradle project configuration is committed. Wrapper distribution properties point to Gradle 8.13, but wrapper launch scripts/JAR are not included yet. A successful build has not yet been run; do not treat this repository state as a verified APK.
