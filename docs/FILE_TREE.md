# Chess+ — repository file tree

Snapshot inspected on 2026-12-17 from the GitHub `main` branch. This is the complete tree returned by GitHub at that time.

```text
ChessPlus/
├── README.md                         # Project overview and documentation index
├── SOUND_CREDITS.md                  # Sources and licenses for bundled sound assets
├── docs/
│   ├── RULES.md                      # Full rules and JoJo mod design specification
│   ├── PROJECT_STATE.md              # Implemented/planned state and build notes
│   ├── FILE_TREE.md                  # This file: tree and file purposes
│   ├── TASKS.md                      # Tasks, bugs, fixes and open questions
│   └── DEVELOPMENT_RULES.md          # Mandatory collaboration and repository rules
└── app/
    └── src/
        └── main/
            ├── AndroidManifest.xml   # Android app/activity declaration
            ├── assets/
            │   └── sounds/
            │       ├── capture.mp3.b64   # Capture sound, Base64-encoded
            │       ├── check.mp3.b64     # Check sound, Base64-encoded
            │       ├── checkmate.mp3.b64 # End/checkmate sound, Base64-encoded
            │       └── move.ogg.b64      # Move sound, Base64-encoded
            ├── java/
            │   └── com/chessplus/game/
            │       ├── ChessAI.java          # AI search/evaluation and difficulty
            │       ├── ChessBoardView.java   # Board drawing, selection, hints, animation
            │       ├── ChessGame.java        # Board state, chess rules, move history
            │       ├── ChessSoundPlayer.java # Sound asset decoding and playback
            │       └── MainActivity.java     # Menu, screens, game flow, player/AI interaction
            └── res/
                └── drawable/
                    └── ic_launcher.xml       # Vector launcher icon
```

## Important omissions in the inspected repository

The tree did not contain Gradle settings/build files or Gradle Wrapper files. Do not treat this inventory as a complete Android Studio/Gradle project until those are restored and committed.

## Preservation rule

A file remains in the repository even if it is currently unused, old, or superseded, unless there is a specific verified reason to remove it and the user has authorized the removal. Do not delete files merely because they are not referenced by the current menu or active gameplay path.
