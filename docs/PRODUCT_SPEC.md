# Chess+ product specification

Status: approved high-level direction from user on 2026-12-17. Detailed screen designs and technical edge cases remain to be implemented.

## Product direction
Build a full-featured Android chess application called **Шахматы+**, using Chess.com as a functional/product reference. The goal is to recreate the broad category of features and quality, not to copy Chess.com's proprietary source code, exact UI artwork, branding, sounds, avatars, piece artwork or other protected assets. All visuals, sounds, icons and branding in Chess+ must be original or properly licensed.

## Main navigation
Replace the temporary starter menu with a main navigation experience inspired by the structure and polish of Chess.com. The primary destinations requested by the user are:
1. Local game
2. Mods
3. Online game
4. Settings

The main screen should also include a user/avatar presentation area. Since accounts are not required, the avatar/profile identity is local to the device and does not imply a cloud account.

## Game modes and constraints

### Local game
- Play a complete standard chess game locally.
- Support two players sharing one device.
- No chess-playing bot/opponent is required; the user explicitly says there should be no bot.
- The chessboard, pieces, move interaction, legal move validation, check/checkmate/stalemate, castling, en passant, promotion, clocks, move history, captured pieces and game-end handling are expected parts of a complete chess experience.

### Online game
- Multiplayer over the same local Wi-Fi network (LAN).
- No account registration or sign-in.
- No external matchmaking/backend/cloud account system is included in the requested initial scope.
- The app needs a host/create-room and join-room flow, local network discovery or a practical connection method, synchronized game state, reconnect/error handling and clear connection status.
- LAN play means devices must be on the same reachable network; it is not internet matchmaking. Do not describe it as global online play.
- Technical design must account for Android local-network permissions and network changes on supported Android versions.

### Mods
- Provide a mod browser/selection area and a framework so game rules and content can be changed without destabilizing standard chess.
- JoJo mod is a known planned mod from the existing project context. Its detailed mechanics must be preserved from the user's separately specified rules and not invented.
- Standard chess and each mod must be isolated so mod rules do not leak into standard games.

### Settings
- A dedicated settings area is required.
- Exact settings categories and controls remain to be designed; likely areas include board/theme, pieces, sounds, coordinates, move highlighting, notation, clocks and local profile/avatar.

## Analysis and teaching

### Brilliant moves ("бриллиантовые ходы")
- User requests a brilliant-move feature analogous in concept to chess analysis labels.
- Treat this as a move-quality classification/annotation, not a purchasable diamond currency, unless the user later specifies otherwise.
- Do not claim engine-grade accuracy until an analysis engine and evaluation thresholds are implemented and tested.

### AI teacher after the game
- After a completed game, provide an AI-assisted review/teacher explaining important decisions, mistakes, missed opportunities and candidate improvements.
- This is a post-game coach, not an in-game chess opponent. The user explicitly excludes playing against a bot.
- The analysis must be based on the actual recorded game and positions. It should distinguish engine-calculated facts from natural-language explanations.
- Engine integration, on-device performance, offline behavior and whether an external AI service is allowed remain technical decisions to settle during implementation. Do not silently require an account or paid API.

## Design and assets
- User wants the board, pieces, sounds, avatar and the broader chess-app experience implemented.
- Create original Chess+ assets: app icon, avatar system/default avatars, board themes, piece set, move/capture/check/castling/promotion/game-end sounds and UI illustrations.
- Do not extract/copy proprietary Chess.com sounds, exact icon/avatar art, exact piece set or source assets. Functional inspiration is acceptable; direct asset copying is not.
- Provide selectable visual themes where appropriate, but prioritize a coherent original identity.

## Delivery and quality expectations
- User requests the whole feature set to be documented in GitHub first, then complete source code delivered in the conversation.
- GitHub is project memory/documentation, not the user's local build target.
- Code delivery must include full files and exact project-relative paths for every file.
- No artificial source-length limits.
- A complete implementation should be delivered as a coherent project snapshot, not as disconnected fragments.
- Build failures are expected to be debugged after delivery, but the assistant must not falsely claim a build succeeded.
- Keep implemented, delivered, imported, built and tested statuses separate.

## Scope exclusions
- No required user account, registration or login.
- No chess-playing bot opponent.
- No global internet matchmaking in the currently requested online scope; online means same-Wi-Fi LAN.
- No copying Chess.com's protected source code, branding or proprietary assets.

## Open technical decisions
- LAN connection UX: automatic discovery vs room code/IP fallback.
- Whether LAN sessions need a host-authoritative protocol or another synchronization model.
- Local profile/avatar customization details.
- Exact settings list and theme/piece pack options.
- Analysis engine choice and whether post-game teacher must work fully offline.
- Definition/thresholds for brilliant moves and other annotations.
