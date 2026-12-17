# Chess+ — tasks and issue log

## Completed: project decisions (2026-12-17)

- [x] Project name: chess.com+.
- [x] App display name: Шахматы+.
- [x] Valid package: com.games.chesscomplus.
- [x] Programming language: Kotlin.
- [x] UI: XML layouts + native Android Views.
- [x] Template: XML Activity.
- [x] Build scripts: Kotlin DSL.
- [x] Gradle: 8.0.
- [x] Android Gradle Plugin pairing: 8.0.2.
- [x] Kotlin Gradle Plugin pairing: 1.8.20.
- [x] JDK: 17.
- [x] minSdk: 29.
- [x] compileSdk/targetSdk baseline: 33.
- [x] Collaboration rule: GitHub is assistant memory; actual project files are delivered to the user.

## Priority 1 — create the new Kotlin/XML project for the user

- [ ] Prepare Kotlin DSL Gradle settings and root build files.
- [ ] Prepare app module Gradle file with selected package and SDK values.
- [ ] Prepare Android manifest and XML Activity layout.
- [ ] Prepare Kotlin launcher Activity.
- [ ] Implement green main menu with Local / Online / Mods navigation.
- [ ] Implement local chessboard and connect a Kotlin chess rules engine.
- [ ] Prepare original launcher icon/avatar artwork.
- [ ] Prepare original or appropriately licensed chess piece artwork.
- [ ] Prepare original or appropriately licensed chess sounds.
- [ ] Deliver all complete files and assets to the user in the conversation.
- [ ] Record exact delivered file tree and versions here.

## Priority 2 — build and verify

- [ ] User imports the delivered project into the local IDE.
- [ ] Run Gradle sync with Gradle 8.0 / AGP 8.0.2 / Kotlin 1.8.20 / JDK 17.
- [ ] Run clean debug build.
- [ ] Fix compile/resource/Gradle errors from exact diagnostics.
- [ ] Install and test on the user's phone and tablet.
- [ ] Verify board sizing, touch handling and piece rendering.

## Priority 3 — game features

- [ ] Finish complete classic chess rules and UI.
- [ ] Add move list, captured pieces and clocks.
- [ ] Add AI opponent.
- [ ] Add settings.
- [ ] Implement online multiplayer.
- [ ] Implement mod framework.
- [ ] Add JoJo mod after unresolved rules are clarified.

## Known status

- New Kotlin/XML source: not yet prepared/delivered.
- New APK build: not run.
- Online mode: planned, not implemented.
- Mod framework: planned, not implemented.
- Exact Chess.com assets: do not copy without permission; use original/licensed alternatives.

## Bug log

No new Kotlin/XML build errors have been observed because the new project has not yet been built.
