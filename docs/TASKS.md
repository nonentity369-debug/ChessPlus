# Tasks

## Completed
- [x] Confirm project name, app label and intended package.
- [x] Confirm Kotlin, XML Activity and Kotlin DSL.
- [x] Confirm Gradle 8.0 / AGP 8.0.2 / Kotlin 1.8.20 / JDK 17 / SDK levels.
- [x] Deliver first Android project scaffold archive to user.
- [x] Add mandatory rule: every code delivery includes exact project-relative paths.
- [x] Add rule to update/check GitHub project memory after every conversation turn and verify every write.
- [x] Record the user's full product direction in `docs/PRODUCT_SPEC.md`.

## Current debugging
- [ ] Identify local resource file referencing `Theme.AppCompat.Light.DarkActionBar`.
- [ ] Identify references to `colorPrimary`, `colorPrimaryDark`, `colorAccent`.
- [ ] Reconcile local resource files with repository snapshot.
- [ ] Deliver full corrected resource files with exact paths.
- [ ] Re-run debug build and record actual result.

## Phase 1: core chess
- [ ] Design chess domain model and immutable game state.
- [ ] Implement complete legal move generation.
- [ ] Implement check, checkmate, stalemate, castling, en passant, promotion, repetition and draw rules.
- [ ] Implement move notation/history, captured pieces and clocks.
- [ ] Build responsive chessboard UI and interaction.
- [ ] Add original board/piece themes and move/capture/check/castling/promotion/game-end sounds.
- [ ] Implement local two-player game on one device.

## Phase 2: app experience
- [ ] Replace starter menu with navigation: Local game, Mods, Online game, Settings.
- [ ] Implement original app icon, local avatar/profile identity and profile presentation (no account).
- [ ] Implement settings and appearance/audio controls.

## Phase 3: LAN multiplayer
- [ ] Implement host/create game and join game on same Wi-Fi/LAN.
- [ ] Choose discovery + room code/IP fallback design.
- [ ] Implement authoritative/safe move synchronization and state validation.
- [ ] Handle permissions, connection loss, reconnect and host departure.
- [ ] No registration, login or global matchmaking in current requested scope.

## Phase 4: mods
- [ ] Implement isolated mod API/framework.
- [ ] Add mod selection and details.
- [ ] Implement JoJo mod from the user's exact previously specified rules; do not invent missing mechanics.

## Phase 5: analysis and teaching
- [ ] Select and integrate chess analysis engine.
- [ ] Define brilliant-move and other move-quality classification thresholds.
- [ ] Implement post-game analysis of actual recorded positions and moves.
- [ ] Implement AI teacher explanations and candidate improvements.
- [ ] Ensure analysis is not a chess-playing bot opponent.
- [ ] Decide offline behavior and whether any external AI service is allowed; do not silently require accounts or paid APIs.

## Product constraints
- [x] No user accounts/login required.
- [x] No chess-playing bot opponent.
- [x] Online mode means same-Wi-Fi LAN multiplayer for now, not global matchmaking.
- [x] Original/licensed assets only; do not copy Chess.com's proprietary source/art/sounds/branding.
- [x] "Brilliant moves" provisionally means move-quality annotations, not diamond currency.

## Status
Product scope is documented but not implemented. Existing delivered project is only a starter scaffold. The user's latest reported build failed during resource linking; the exact local cause remains unknown. No successful Android build is verified.
