# Project state

## Current configuration
- Project: chess.com+
- App label: Шахматы+
- Package: com.games.chesscomplus
- Kotlin, Android XML Views, XML Activity, Kotlin DSL
- Gradle 8.0, AGP 8.0.2, Kotlin plugin 1.8.20, JDK 17
- minSdk 29, compileSdk 33, targetSdk 33

## Delivered starter snapshot
A first local-project starter archive has been prepared and delivered in the conversation as `chess_com_plus_starter.zip`.
It contains 12 files: Gradle Kotlin DSL configuration, wrapper properties, manifest, MainActivity, one XML layout, colors, strings, theme and a readme.
The starter shows a green main menu with Local Game, Online and Mods buttons. Local Game opens a placeholder screen; Online and Mods show development notices.

## Important limitations
- This is only an application scaffold, not a playable chess game.
- Chessboard, pieces, legal move engine, clocks, AI, online play and mod framework are not implemented.
- The archive does not include `gradle-wrapper.jar`.
- No Android build or device test has been run. Do not claim it compiles until verified.
- The delivered archive is for the user's local IDE. GitHub remains project memory, not the user's build workspace.

## Next implementation
Implement the actual local chess screen and rules engine, then add settings, AI, online and mods in staged increments.
