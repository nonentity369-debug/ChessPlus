# Chess+ — repository and local-project file inventories

Updated 2026-12-17.

## Important distinction

This GitHub tree is the assistant's project memory repository. It is not necessarily the user's local Android project tree. The user receives the actual working source files and assets through the conversation. Do not assume a repository file is already imported into the user's IDE.

## New target project tree (planned; not yet delivered)

The following is the intended Kotlin/XML project layout. It is a plan, not a claim that these files already exist locally.

    chess.com+/
    ├── settings.gradle.kts
    ├── build.gradle.kts
    ├── gradle.properties
    ├── gradle/wrapper/gradle-wrapper.properties
    └── app/
        ├── build.gradle.kts
        └── src/main/
            ├── AndroidManifest.xml
            ├── java/com/games/chesscomplus/
            │   └── MainActivity.kt
            └── res/
                ├── layout/activity_main.xml
                ├── drawable/ (original app icon, board and piece resources)
                ├── values/
                │   ├── colors.xml
                │   ├── strings.xml
                │   └── themes.xml
                └── mipmap-*/ (launcher icon variants)

Additional Kotlin classes, layouts, drawables, fonts and sound resources will be added when required. Expand this into the exact delivered tree as files are prepared.

## Historical repository tree

The current repository still contains the earlier Java/Groovy prototype:
- Root Groovy Gradle files: settings.gradle, build.gradle.
- App Groovy Gradle file: app/build.gradle.
- Old Java UI and chess engine under app/src/main/java/com/.
- Old sound assets under app/src/main/assets/sounds/.
- Existing documentation under docs/.

These files are retained for history/reference. They are not the new Kotlin/XML target project and should not be blindly copied into it.

## Inventory maintenance rule

When Kotlin/XML files are delivered, update the planned tree into a complete exact file inventory with each file's purpose and delivery status. Do not claim a local file exists until it has been delivered or inspected.
