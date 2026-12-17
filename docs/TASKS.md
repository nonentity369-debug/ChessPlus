# Tasks

## Completed
- [x] Confirm project name, app label and intended package.
- [x] Confirm Kotlin, XML Activity and Kotlin DSL.
- [x] Confirm Gradle 8.0 / AGP 8.0.2 / Kotlin 1.8.20 / JDK 17 / SDK levels.
- [x] Deliver first Android project scaffold archive to user.
- [x] Add mandatory rule: every code delivery must include the exact project-relative path for every file.
- [x] Add rule to update/check GitHub project memory after every conversation turn and verify every write.

## Current debugging
- [ ] Identify the local resource file that references `Theme.AppCompat.Light.DarkActionBar`.
- [ ] Identify where `colorPrimary`, `colorPrimaryDark` and `colorAccent` are referenced.
- [ ] Reconcile local resource files with the repository snapshot.
- [ ] Deliver full corrected resource files with exact paths.
- [ ] Re-run debug build and record the actual result.

## Current scaffold limitations
- [ ] Add gradle-wrapper.jar or generate wrapper through the user's IDE.
- [ ] Verify layout on phone and tablet.

## Priority 1: playable local chess
- [ ] Implement chessboard UI and original piece assets.
- [ ] Implement complete legal move generation.
- [ ] Implement check, checkmate, stalemate, castling, en passant and promotion.
- [ ] Add move history, captured pieces and clocks.
- [ ] Deliver every changed/new file with its full project-relative path.

## Priority 2: core application
- [ ] Settings screen.
- [ ] Local game setup.
- [ ] AI opponent.
- [ ] Original sound effects and app icon integration.

## Priority 3: future modes
- [ ] Online multiplayer.
- [ ] Mod selection and mod framework.
- [ ] JoJo mod.

## Status
The delivered archive is a starter scaffold only, not a playable chess game. The user's latest reported build failed during Android resource linking because the local resource set references an AppCompat theme and color attributes that were not found. The exact local source of those references remains unidentified. No successful Android build has been verified.
