# Chess+ — Complete game rules and design specification

**Status labels**
- **Implemented:** confirmed in the current checked-in source.
- **Confirmed design:** explicitly requested by the user, but not yet implemented.
- **Unresolved:** the user has not fully specified the rule. Do not invent an answer.
- **Future idea:** desired direction, not a finalized implementation.

This document must preserve the user's rules in full. Do not shorten, silently reinterpret, or merge distinct mechanics.

# 1. Classic chess

## Implemented

The current base game is ordinary chess:
- Standard chess pieces and movement.
- Legal move generation and check handling.
- Checkmate and draw handling.
- Pawn promotion choices: queen, rook, bishop or knight.
- Move history and undo.
- Local two-player game on one device.
- AI opponent with three selectable difficulty levels: easy, medium and hard.

The exact implementation is in `app/src/main/java/com/chessplus/game/ChessGame.java`, `ChessAI.java` and `MainActivity.java`.

# 2. JoJo mod

The JoJo mod is the first planned general mod. The rules below are the user's design notes, not proof that the mechanics already exist in code.

## 2.1 Superhuman speed

**Confirmed design, with an unresolved condition:**
- Pawns and kings can move two squares instead of one.
- The user specified that this is subject to the normal movement rules.
- The user also mentioned a condition involving phase 2 ("and if 2 phase"), but the exact relationship between the two-square move and phase 2 has not been clarified.

Do not assume that every pawn/king can always move two squares, or that phase 2 is definitely required, until this is clarified.

## 2.2 Two phases / hit points

**Confirmed design:**
- Every piece has two phases.
- Phase 1 represents 1 HP.
- Phase 2 has more HP than phase 1.
- A piece can restore its phase.
- A piece starts in phase 1.
- The king has 2 HP.

**Unresolved:** the exact HP value of phase 2 for ordinary pieces, the restoration method/cost, whether phase 2 is identical for every piece, and the relationship between the king's 2 HP and the general phase system need to be specified.

## 2.3 Vampire capture choice: absorb blood or create a zombie

**Confirmed design:**
- When a vampire captures an eligible enemy, the player chooses one of two outcomes:
  1. Absorb blood to gain phase 2 / additional HP.
  2. Create a zombie.
- These two outcomes are mutually exclusive for that capture. The player cannot both absorb blood and create a zombie from the same captured piece.
- Blood/phase bonuses do not stack if the vampire already has the relevant phase/bonus unspent.
- Vampires cannot absorb blood from undead pieces.
- Vampires cannot create zombies from undead pieces (vampires or zombies).
- When creating a zombie, its color indicates its side:
  - White side: light green.
  - Black side: dark green.
- The zombie uses the normal movement of its original chess piece.
- A note from the original discussion says the vampire remains on the movement trajectory/endpoint; the exact intended placement interaction needs confirmation before implementation.

**Unresolved:** exact eligibility rules, whether the captured piece is replaced by the zombie or the zombie appears elsewhere, and the precise interpretation of the vampire's position/trajectory note.

## 2.4 Vampire race selection

**Confirmed design note:**
- Race is selectable.
- A selection described as one race means all pieces are vampires. Preserve this distinction in the mode/race selection design.

**Unresolved:** whether the player selects one race for their entire army, whether each piece can receive a different race, and how this interacts with mixed-race setups.

## 2.5 Freezing

**Confirmed design:**
- A piece can freeze an adjacent target.
- Activating the freeze costs the user's turn/move.
- The freeze lasts for two turns of the side that applied it (the original wording specifies two turns for that side).
- A frozen piece cannot move.
- A freeze can eliminate a target with 2 HP in one use.

**Unresolved:** the original note also mentioned using it on "kill", but the exact meaning is ambiguous. The exact timing of the two-turn duration and whether a frozen piece can still be captured/attacked need specification.

## 2.6 Parasite

**Confirmed design:**
- A parasite can be used once per game.
- It is applied to an unprotected enemy piece.
- Applying it does not cost a move/turn.
- The parasite remains associated with its owner until it "eats" the host.

**Unresolved:** what counts as protection, what "eats" means mechanically, how the host is affected while infected, and what happens to the parasite/owner afterward.

## 2.7 Hypnosis

**Confirmed design:**
- Hypnosis activates after an enemy has spent two consecutive turns inside the vampire's damage zone.
- Hypnosis ends when the enemy leaves that zone.
- Hypnosis is not fragile.
- A hit on a 2-HP target removes hypnosis.

**Unresolved:** the exact effects of hypnosis, the precise definition of the vampire's damage zone, and whether a hit on a 1-HP target also removes it.

## 2.8 King eye-fluid laser

**Confirmed design:**
- The king has an eye-fluid laser ability.
- It can be activated once per game.
- Activation is by double-tapping.
- The laser travels along a line and pierces through pieces.
- It deals 1 HP of damage.
- It can kill allied pieces too.
- It can be deactivated by tapping another piece or by tapping the king again.

**Unresolved:** exact line direction/targeting, range, whether the laser fires immediately or remains active, and whether the once-per-game limit applies to activation or firing.

## 2.9 Spikes

**Confirmed design:**
- Spikes cost a move to activate.
- Spikes require phase 2.
- The piece can still move while spikes are active.
- If the piece deals no damage for three of its own turns, spikes automatically turn off.
- Manually deactivating spikes costs a move.
- When an attacker hits a spiked piece, both the attacker and the spiked piece damage each other.

**Unresolved:** exact damage amount, whether damage is simultaneous, and how spike damage interacts with phase/HP and other abilities.

## 2.10 Daylight and sunlight

**Confirmed design:**
- The mod has day/night.
- During daytime, a piece burns if the vertical line directly above it is completely clear/open.
- Darkness/night affects visibility.

**Unresolved:**
- Exact definition of "directly above" from the board's orientation.
- Whether the check considers only the same file or other geometry.
- What happens at board edges.
- Exact burn damage and timing.
- Whether allied pieces block sunlight.
- How day/night changes over time.

Do not fill in these gaps by guessing.

## 2.11 Invisible enemy detection

**Future idea / planned mechanic:**
- The user wants a way to sense invisible enemies.
- Exact detection radius, duration, cost, and which races/abilities can detect them are not specified.

## 2.12 Victory condition

**Confirmed design:**
- Victory is achieved by killing all enemy pieces.

**Unresolved:** how this interacts with the king's role, check/checkmate, stalemate, and classic chess end conditions in modded matches.

## 2.13 Random abilities and character customization

**Confirmed design direction:**
- Pieces can have random abilities.
- Players can select race, fighting style and Stand combinations.
- The game should support different combinations rather than forcing one fixed build.

**Unresolved:** selection limits, randomization rules, whether abilities are assigned per piece or per army, and whether combinations are restricted by race.

## 2.14 Multiplayer

**Mandatory planned feature:**
- LAN/Wi-Fi multiplayer is required.
- It is not optional as a long-term project direction.
- It is not implemented in the currently checked-in source tree.

# 3. Other mod design

The first general mod is JoJo. Further mods are intended to be addable to Chess+; no additional complete mod rule sets are recorded here yet. Add future rules as the user states them, retaining all original details.

# 4. Rule integrity

- Confirmed design is not the same as implemented code.
- Unresolved rules must remain explicitly unresolved.
- Never silently invent numbers, durations, damage, ranges, targeting rules, or edge cases.
- When the user clarifies a rule, update this document and the relevant task/state documents in the same development session.
