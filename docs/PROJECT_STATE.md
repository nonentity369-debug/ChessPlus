# Chess+ — project state

Last repository inspection: 2026-12-17. This document describes the checked-in repository, not assumptions about a local copy.

## Repository

- GitHub: https://github.com/nonentity369-debug/ChessPlus
- Default branch: `main`
- Package namespace in source: `com.chessplus.game`
- Checked-in source language: Java
- Android activity: `MainActivity`

## Implemented in the current source

| Feature | Current status | Main file |
|---|---|---|
| Classic chess game logic | Present in source | `ChessGame.java` |
| Legal move generation / check / end state | Present in source | `ChessGame.java` |
| Pawn promotion | Present in source and UI | `ChessGame.java`, `MainActivity.java` |
| Local two-player game on one device | Present in source | `MainActivity.java` |
| AI opponent | Present in source | `ChessAI.java`, `MainActivity.java` |
| Easy / medium / hard AI difficulty | Present in source | `ChessAI.java`, `MainActivity.java` |
| Undo | Present in source | `ChessGame.java`, `MainActivity.java` |
| Board rendering and legal-move hints | Present in source | `ChessBoardView.java` |
| Move animation | Present in source | `ChessBoardView.java` |
| Move / capture / check / game-end sounds | Present in source | `ChessSoundPlayer.java`, assets |
| Custom dark/orange interface | Present in source | `MainActivity.java` |
| Launcher icon | Present in source | `ic_launcher.xml` |

Presence in source does not by itself prove that the app has been built and tested successfully on the user's current device. Record actual test results in TASKS.md.

## Planned, not implemented in current source

- JoJo mod and its phase/HP system.
- Races, fighting styles, Stands and combinations.
- Special abilities and random abilities.
- Vampire, zombie, parasite, hypnosis, freeze, laser and spike mechanics.
- Day/night, sunlight and invisibility/detection.
- LAN/Wi-Fi multiplayer.
- A general mod selection/management system.

Full specification: [RULES.md](RULES.md).

## Build configuration issue

The complete GitHub tree retrieved on 2026-12-17 contains no:
- `settings.gradle` / `settings.gradle.kts`
- root `build.gradle` / `build.gradle.kts`
- `app/build.gradle` / `app/build.gradle.kts`
- `gradlew` / `gradlew.bat`
- `gradle/wrapper/*)

Therefore the repository, as currently checked in, does not contain enough visible Gradle project configuration for a reproducible standard Gradle build. This must be investigated before making claims about buildability. Do not guess the user's local project configuration.

## Known technical details

- `AndroidManifest.xml` declares `com.chessplus.game.MainActivity` as launcher activity.
- Activity is portrait-oriented.
- App label is Chess+.
- Theme is Android Material Light NoActionBar, while the app draws a dark custom interface.
- Sound files are stored as Base64 text assets and decoded at runtime; see SOUND_CREDITS.md.
- The last recorded repository commit before this documentation pass was `71b310e522902f4eb9c14ef208b7eadc0c4a6a24` ("Keep audio extensions when decoding bundled sounds").

## Current code is authoritative

For exact code, read the source files in `app/src/main/java/com/chessplus/game/`. This status document is an inventory, not a substitute for source. When source changes, refresh the inventory and code references.
