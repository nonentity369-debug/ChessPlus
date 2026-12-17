# Chess+ — tasks and issue log

## Completed in the 2026-12-17 native-project setup

- [x] Selected Native Project → No Activity; created the launcher Activity manually.
- [x] Set project name to Chess+.
- [x] Set Russian application label to Шахматы+.
- [x] Selected package/application ID `com.games.chessplus`.
- [x] Selected Java and native Android Views/custom View (no Compose).
- [x] Selected Groovy DSL.
- [x] Added AGP 8.13.0 / Gradle 8.13 / JDK 17 configuration.
- [x] Set minSdk 23, compileSdk 36 and targetSdk 35.
- [x] Added dark-green main menu with Local Game, Online and Mods entries.
- [x] Added local two-player chess screen and custom chessboard view.
- [x] Connected the new UI to the preserved chess rules engine.
- [x] Added legal move hints, selection and previous-move highlighting.
- [x] Added promotion dialog, undo and restart.
- [x] Preserved all old source files and sound assets.

## Priority 1 — build and verify

- [ ] Add Gradle wrapper scripts and wrapper JAR, or confirm AndroidIDE supplies them.
- [ ] Open/sync the project in AndroidIDE.
- [ ] Run a clean debug build.
- [ ] Fix any compile/resource/Gradle errors and record exact diagnostics.
- [ ] Install and test on the user's Android device.
- [ ] Verify board sizing and piece glyph rendering on device.
- [ ] Test castling, en passant, promotion, check, checkmate, stalemate, undo and restart.

## Priority 2 — improve classic chess

- [ ] Add a move list / algebraic notation.
- [ ] Add captured-piece display.
- [ ] Add clocks and optional time controls.
- [ ] Add AI opponent to the new green UI.
- [ ] Add settings for board orientation and coordinates.
- [ ] Add move/capture/check sounds using the preserved audio assets.
- [ ] Add user-provided avatar after the user supplies it.

## Priority 3 — major planned modes

- [ ] Design and implement online multiplayer transport/server.
- [ ] Design a mod framework.
- [ ] Add mod selection screen and JoJo mod entry.
- [ ] Implement JoJo mod only after unresolved rule details are clarified.

## Known limitations in this initial UI

- Online and Mods are navigable information screens, not functioning network/mod systems yet.
- No AI selection is exposed in the new green menu yet.
- The new board uses Unicode chess glyphs; final appearance must be checked on the actual device.
- No successful Gradle build or device test has been recorded yet.

## Bug log

No confirmed runtime bug has been reproduced yet. Add exact reproduction details, expected/actual behavior, cause, fix and test result when an issue is found.
