# Tasks

## Implemented in source snapshot 0.1
- [x] New standalone Kotlin/XML Android project scaffold, package com.games.chesscomplus.
- [x] Main navigation: Local Game, Mods, Wi-Fi Online, Settings.
- [x] Interactive 8x8 board.
- [x] Local two-player game.
- [x] Chess move generation and legal king-safety filtering.
- [x] Castling, en passant, queen-default promotion.
- [x] Check, checkmate, stalemate, 50-move draw, insufficient material, threefold repetition.
- [x] Manual-IP TCP LAN host/join and basic move synchronization.
- [x] Basic local settings.
- [x] Transparent heuristic post-game summary.
- [x] Standalone chess engine compilation and smoke test.

## Remaining core-game work
- [ ] Add move notation/SAN, complete move list, PGN export/import and takeback.
- [ ] Add clocks and time controls.
- [ ] Expand rule regression tests, especially castling, en passant, promotion, repetition and draw edge cases.
- [ ] Improve board coordinates, accessibility, responsive layout and piece assets.
- [ ] Add original audio assets and sound settings.

## LAN multiplayer
- [x] Manual-IP TCP host/join on port 38291.
- [x] Basic host-White/client-Black move exchange.
- [ ] Automatic discovery / room code.
- [ ] Robust protocol framing, validation, reconnect, timeout, host departure and network-change handling.
- [ ] End-to-end tests on two Android devices.

## Mods
- [ ] Build isolated mod API and mod ruleset lifecycle.
- [ ] Implement JoJo mod only after exact mechanics are recovered. Do not invent missing rules.
- [ ] Add mod selection, descriptions and per-mod settings.

## Analysis and teaching
- [ ] Integrate Stockfish or another real chess analysis engine.
- [ ] Implement engine-backed move evaluations and brilliant-move classification.
- [ ] Implement actual post-game AI teacher based on engine lines and recorded positions.
- [x] Basic non-engine heuristic review is present; do not describe it as AI or engine analysis.

## Verification / delivery
- [x] Deliver source ZIP with full file tree.
- [x] Compile standalone chess engine and pass initial-position/e2-e4 smoke test.
- [ ] Run Android Gradle build in Android SDK environment.
- [ ] Install and test on Android device.
- [ ] Mirror complete new source snapshot under a dedicated GitHub directory without overwriting legacy app.
