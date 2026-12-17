# Chess+

Chess+ — Android chess project. The project is intended to grow from a classic chess app into a customizable chess game with mods, races, fighting styles, Stands, special abilities and multiplayer.

> **Documentation rule:** This repository is the source of truth for the project. Every development session must update the complete project state, not merely append a note about the newest change. See `docs/DEVELOPMENT_RULES.md`.

## Current repository state

- Default branch: `main`
- Current implementation language in the checked-in source: Java
- Android entry point: `com.chessplus.game.MainActivity`
- Current checked-in implementation: classic chess, local two-player mode on one device, AI opponent with three difficulty levels, undo, pawn promotion, board animation, sound effects and custom visual styling.
- The JoJo mod is a design/specification, not an implemented feature in the current source tree.
- LAN/Wi-Fi multiplayer is a mandatory planned feature, not currently implemented.
- The repository tree currently contains no Gradle build files or Gradle Wrapper. Build configuration must be recovered/added and verified before claiming that a clean checkout can be built.

## Documentation index

- [Full game rules and mod specification](docs/RULES.md)
- [Project state and implementation inventory](docs/PROJECT_STATE.md)
- [Complete current file tree and file purposes](docs/FILE_TREE.md)
- [Tasks, bugs, unresolved questions and fixes](docs/TASKS.md)
- [Mandatory development and collaboration rules](docs/DEVELOPMENT_RULES.md)
- [Sound asset credits](SOUND_CREDITS.md)

## Current source files

The actual current code is stored in the repository, not copied into a shortened summary:

- `app/src/main/java/com/chessplus/game/MainActivity.java`
- `app/src/main/java/com/chessplus/game/ChessGame.java`
- `app/src/main/java/com/chessplus/game/ChessBoardView.java`
- `app/src/main/java/com/chessplus/game/ChessAI.java`
- `app/src/main/java/com/chessplus/game/ChessSoundPlayer.java`

When code changes, update the source file itself and then update the project documentation and file inventory. Never replace working source with a prose description.

## Current visual direction

The checked-in interface uses a dark background with orange accents, a custom chess-themed avatar/logo, large touch-friendly controls and a portrait layout. Do not silently redesign this direction.

## Sound assets

Four sounds are currently stored as Base64 text files and decoded by the app at runtime. Their sources and licenses are documented in [SOUND_CREDITS.md](SOUND_CREDITS.md).
