# Chess+ — tasks, bugs, fixes and unresolved questions

This is the persistent project task log. Keep completed tasks as history; do not erase them when new work begins.

## Priority 1 — repository/build integrity

- [ ] Investigate why Gradle build files and Gradle Wrapper are absent from the GitHub tree.
- [ ] Compare the GitHub repository with the actual current local project before creating build files.
- [ ] Restore/commit the correct Gradle configuration without guessing versions or overwriting newer local work.
- [ ] Verify a clean build after the configuration is restored.
- [ ] Record Android Gradle Plugin, Gradle, JDK, compile SDK, min SDK and target SDK only after reading the real project configuration.

## Priority 2 — specification and implementation planning

- [ ] Clarify the exact phase 2 HP amount and restoration rules.
- [ ] Clarify how the two-square pawn/king movement condition relates to phase 2.
- [ ] Clarify zombie placement and the note about the vampire remaining on its movement trajectory/endpoint.
- [ ] Clarify freeze duration timing and the original note about using freeze on "kill".
- [ ] Define parasite protection, host effects, "eating" and aftermath.
- [ ] Define hypnosis effects and the exact vampire damage zone.
- [ ] Define laser targeting, range, firing/active behavior and once-per-game trigger.
- [ ] Define spike damage amount and simultaneous damage resolution.
- [ ] Define day/night timing, sunlight geometry, burn damage and edge cases.
- [ ] Define invisible-enemy detection.
- [ ] Define race selection scope and per-piece vs per-army customization.
- [ ] Define victory handling in modded games, including king/checkmate/stalemate interaction.

## Priority 3 — major planned features

- [ ] Design the mod architecture so new mods can be added without rewriting the classic chess core unnecessarily.
- [ ] Implement the JoJo mod only after its unresolved rules are specified.
- [ ] Implement LAN/Wi-Fi multiplayer. This is a mandatory project requirement.
- [ ] Add the race / fighting style / Stand selection system.
- [ ] Add random abilities and define their assignment rules.
- [ ] Add day/night and visibility systems.

## Existing implementation — verify on device

- [ ] Build and launch the current classic chess version on the target Android device.
- [ ] Test local two-player mode.
- [ ] Test all three AI difficulty levels.
- [ ] Test undo in local and AI games.
- [ ] Test promotion choices.
- [ ] Test move/capture/check/end sounds.
- [ ] Test board rendering, hints and movement animation.
- [ ] Record actual device/build results here after testing.

## Bug and fix log

No specific confirmed open runtime bug has been entered in this document yet. Do not invent bug reports.

When a bug is found, record:
1. Date and affected version/commit.
2. Exact reproduction steps.
3. Expected behavior.
4. Actual behavior.
5. Root cause, if known.
6. Files changed.
7. Fix made.
8. Build/test result.
9. Commit link.

Keep fixed bugs in the log with a **Fixed** status instead of deleting their history.
