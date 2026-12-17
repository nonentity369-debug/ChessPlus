# Project state

## Current configuration
- Project: chess.com+
- App label: Шахматы+
- Package: com.games.chesscomplus
- Kotlin, Android Views, XML resources, Kotlin DSL
- Gradle 8.0, AGP 8.0.2, Kotlin plugin 1.8.20, JDK 17
- minSdk 29, compileSdk 33, targetSdk 33

## Delivered implementation snapshot (2026-12-17)
A new standalone source project was generated and delivered as chessplus_source_0_1.zip in the conversation. Project root folder inside the archive: chessplus_full/.
It contains a real first implementation, not just the old menu scaffold:
- Main menu with Local Game, Mods, Wi-Fi Online and Settings.
- Interactive board and local two-player play.
- Kotlin chess rules engine with legal move filtering, castling, en passant, promotion to queen by default, check/checkmate/stalemate, 50-move draw, insufficient material and threefold repetition.
- Basic manual-IP TCP LAN host/join, host=White/client=Black, move message synchronization.
- Basic local settings and a post-game local material/check summary.

## Verification
- Standalone chess engine compiled successfully with kotlinc.
- Smoke test passed: initial position has 20 legal moves; e2-e4 applies correctly; Black then has 20 legal moves.
- Android Gradle build and device test have NOT been run. This execution environment has Java/Kotlin compiler but no Android SDK/Gradle executable.
- The archive does not contain gradle-wrapper.jar. Use IDE-installed Gradle or regenerate wrapper.
- Do not claim full Android build success.

## Explicitly incomplete
- No Stockfish or other chess analysis engine. Brilliant-move classification is not implemented.
- Current post-game coach is a transparent local heuristic summary, not a generative AI teacher and not engine analysis.
- JoJo mod mechanics are not implemented. Prior conversation search did not recover the complete exact rules; do not invent them.
- LAN currently uses manual IP and a simple TCP line protocol. No automatic discovery, room code, robust reconnect, host migration or hardened protocol.
- No clocks, full SAN/PGN, takeback, sound assets, selectable piece packs, custom avatar editor or finished settings.
- Board pieces currently use system Unicode glyphs, not a custom original vector set.
- No copied Chess.com proprietary assets/source/branding.

## Repository/local-project mismatch
The legacy repository root still contains the older Java/Groovy app (com.games.chessplus). The new Kotlin project uses com.games.chesscomplus and is delivered as a separate project snapshot to avoid silently overwriting legacy files. The GitHub root is project memory; it does not update the user's local IDE project.

## User requirements preserved
- Main navigation: local game, mods, online game, settings.
- No account/login.
- No chess-playing bot.
- Online means same-Wi-Fi/LAN, not global matchmaking.
- Brilliant moves mean move-quality labels, not currency.
- AI teacher is intended as post-game coach, not an opponent.
- Original/licensed visuals and sounds only.
- Every delivered file must have its exact project-relative path.
