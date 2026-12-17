# chess.com+ / Шахматы+

**GitHub is the assistant's project memory and documentation, not the user's local Android project workspace.**

The actual application is built for the user. The assistant delivers complete source files and resources in the conversation; the user imports them into their local Android IDE. GitHub stores decisions, rules, status, file inventory, tasks, errors and session history.

## Agreed Android configuration

- Project name: chess.com+
- Application display name: Шахматы+
- Package/application ID: com.games.chesscomplus
- Programming language: Kotlin
- UI: Android XML layouts and native Android Views
- Template: XML Activity
- Build scripts: Kotlin DSL
- Gradle: 8.0
- Android Gradle Plugin: 8.0.2
- Kotlin Gradle Plugin: 1.8.20
- JDK: 17
- minSdk: 29
- compileSdk: 33
- targetSdk: 33

The package uses valid identifier characters. The visible project name may contain punctuation; the package name may not.

## Collaboration rule

The assistant prepares complete files for the user. GitHub is not the app delivery pipeline and must not be treated as the user's local project. A GitHub commit does not update the user's phone or tablet.

## Asset rule

Use original artwork and sounds or assets with a suitable license. Do not copy Chess.com's proprietary app icon, exact piece artwork, sound files or other protected assets without permission. Original assets may follow the broad green chess-app visual direction.

## Documentation

- Rules: docs/RULES.md
- Project state: docs/PROJECT_STATE.md
- Repository/reference file tree: docs/FILE_TREE.md
- Tasks and issue log: docs/TASKS.md
- Development and collaboration rules: docs/DEVELOPMENT_RULES.md
- Sound credits: SOUND_CREDITS.md

## Status

The earlier Java/Groovy implementation recorded in this repository is historical reference material. It is not the new Kotlin/XML project. New Kotlin/XML files have not yet been delivered or built.
