# Project state

## Current configuration
- Project: chess.com+
- App label: Шахматы+
- Intended package: com.games.chesscomplus
- Kotlin, Android XML Views, XML Activity, Kotlin DSL
- Gradle 8.0, AGP 8.0.2, Kotlin plugin 1.8.20, JDK 17
- minSdk 29, compileSdk 33, targetSdk 33

## Delivered starter snapshot
A first local-project starter archive was prepared and delivered in the conversation as `chess_com_plus_starter.zip`. It contains 12 files: Gradle Kotlin DSL configuration, wrapper properties, manifest, MainActivity, one XML layout, colors, strings, theme and a readme. The starter shows a green main menu with Local Game, Online and Mods buttons. Local Game opens a placeholder screen; Online and Mods show development notices.
This is only a scaffold. It is not a playable chess game and has not been successfully built/verified.

## Latest user-reported build result (2026-12-17)
The user's Android IDE ran a Gradle debug build. SDK Platform 33 was installed successfully and resource processing started, but the build failed at `:app:processDebugResources`.
Reported missing resources:
- `color/colorPrimary`
- `color/colorPrimaryDark`
- `color/colorAccent`
- `style/Theme.AppCompat.Light.DarkActionBar`
- Theme attributes `colorPrimary`, `colorPrimaryDark`, `colorAccent`
Warnings about experimental `android.aapt2FromMavenOverride=/usr/bin/aapt2` and SDK XML v4 were also reported, but were not the fatal error.

## Repository/local-project mismatch
Inspected GitHub main:
- `colors.xml` defines app_background, panel_background, panel_elevated, accent_green, board_light, board_dark, text_primary, text_secondary.
- `strings.xml` defines app_name as Шахматы+.
- `styles.xml` defines AppTheme with parent `@android:style/Theme.Material.NoActionBar`, no AppCompat reference.
- `AndroidManifest.xml` references `@style/AppTheme` and activity `com.games.chessplus.MainActivity`.
- Intended package remains `com.games.chesscomplus`.
- `app/src/main/res/values/themes.xml` was not found.
The local AppCompat/resource-linking failure therefore does not match the inspected repository files. Its exact local source remains unknown. Do not guess the final fix.

## New product direction (2026-12-17)
User requests a comprehensive Chess+ application inspired by Chess.com, with an original implementation and original/licensed assets:
- Main navigation: Local game, Mods, Online game, Settings.
- Full chessboard, pieces, move interactions and standard chess functionality.
- Original sounds, app icon/avatar and visual assets.
- Local two-player game.
- Online multiplayer over the same Wi-Fi/LAN, with no accounts.
- No chess-playing bot.
- Brilliant-move annotations/analysis.
- AI teacher reviewing the game after the game ends.
- Mods framework; JoJo mod is an existing planned mod.
- No registration/login.
Full details and open technical decisions are in `docs/PRODUCT_SPEC.md`.

Important interpretation:
- "Online" in the current request means same-Wi-Fi LAN multiplayer, not global internet matchmaking.
- "Бриллиантовые ходы" is provisionally interpreted as a move-quality annotation, not a diamond currency.
- The AI teacher is a post-game coach, not a playing opponent.
- Recreate broad functionality and product structure, not proprietary Chess.com source code, exact interface artwork, sounds, branding or assets. Chess+ assets must be original or properly licensed.

## Delivery expectations
User wants GitHub documentation updated first, followed by complete code delivery in the conversation. GitHub remains project memory and does not update the user's local app. Every delivered file must have its exact project-relative path. Do not claim build success without a real build.

## Not yet implemented
- Full chessboard and legal chess engine.
- Original pieces, board themes, icon/avatar and sound pack.
- Local game flow.
- LAN host/join/synchronization.
- Mods framework / JoJo mod.
- Settings.
- Brilliant move analysis.
- Post-game AI teacher.
- No successful Android build or device test is verified.

## Next implementation sequence
1. Reconcile starter source files/package/theme against the actual user project and fix resource-linking failure.
2. Implement core chess domain model and complete legal move engine.
3. Implement responsive board UI, local two-player game, notation, clocks, captured pieces and sound/assets.
4. Implement main navigation, local profile/avatar and settings.
5. Implement LAN multiplayer without accounts.
6. Implement mod framework and JoJo mod using the user's exact rules.
7. Implement move-quality analysis and post-game AI teacher without adding a chess-playing bot.
8. Build, test, fix and deliver a complete coherent source snapshot.
