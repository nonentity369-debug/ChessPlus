# Chess+ — current file tree

Updated 2026-12-17 after adding the native Android project and first green UI.

```text
ChessPlus/
├── README.md
├── SOUND_CREDITS.md
├── settings.gradle                         # Gradle project name and module inclusion
├── build.gradle                            # Root Android Gradle Plugin declaration
├── gradle.properties                       # Gradle JVM and AndroidX settings
├── gradle/
│   └── wrapper/
│       └── gradle-wrapper.properties       # Gradle 8.13 distribution settings
├── docs/
│   ├── RULES.md                            # Full game rules and JoJo design
│   ├── PROJECT_STATE.md                    # Current implementation/configuration status
│   ├── FILE_TREE.md                        # This complete file inventory
│   ├── TASKS.md                            # Tasks, known gaps and test log
│   └── DEVELOPMENT_RULES.md                # Mandatory development rules
└── app/
    ├── build.gradle                         # Android app module configuration
    └── src/main/
        ├── AndroidManifest.xml              # Launcher activity and app declaration
        ├── assets/sounds/
        │   ├── capture.mp3.b64              # Preserved legacy capture sound
        │   ├── check.mp3.b64                # Preserved legacy check sound
        │   ├── checkmate.mp3.b64            # Preserved legacy game-end sound
        │   └── move.ogg.b64                 # Preserved legacy move sound
        ├── java/
        │   ├── com/games/chessplus/
        │   │   ├── MainActivity.java        # New Russian green menu and local game flow
        │   │   └── ChessBoardView.java      # Custom 8×8 chessboard drawing and touch input
        │   └── com/chessplus/game/
        │       ├── ChessAI.java             # Preserved earlier AI implementation
        │       ├── ChessBoardView.java      # Preserved earlier orange board renderer
        │       ├── ChessGame.java           # Reused classic chess rules engine
        │       ├── ChessSoundPlayer.java    # Preserved sound decoder/player
        │       └── MainActivity.java        # Preserved earlier orange UI, no longer launcher
        └── res/
            ├── drawable/
            │   └── ic_launcher.xml          # Preserved earlier launcher icon
            └── values/
                ├── colors.xml               # Green palette
                ├── strings.xml               # Russian app name
                └── styles.xml                # Native dark theme
```

## Important

- Old source files and assets are intentionally preserved.
- The new launcher package is `com.games.chessplus`.
- The existing chess rules engine remains in `com.chessplus.game` and is imported by the new Activity.
- The Gradle wrapper JAR and launch scripts are not yet present; only wrapper distribution properties have been added.
