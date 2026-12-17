# Chess+ — mandatory development and collaboration rules

## 1. GitHub is project memory, not the user's project workspace

- Use https://github.com/nonentity369-debug/ChessPlus as persistent documentation and assistant memory.
- The actual application is developed for the user and delivered as complete source/resource files in the conversation.
- Do not treat GitHub as the destination where the user's local project is built or installed.
- Never claim that a GitHub commit updated the user's local project or device.
- GitHub may retain reference snapshots, decisions, rules, current status, tasks, issue history and file inventories.
- The user's local Android project and the latest files delivered to the user are the working application source of truth.
- Update GitHub documentation after each meaningful development session.

## 2. Current agreed Android configuration

- Project name: chess.com+
- Application display name: Шахматы+
- Package/application ID: com.games.chesscomplus
- Programming language: Kotlin.
- UI: Android XML layouts and native Views, not Jetpack Compose.
- Template: XML Activity.
- Build scripts: Kotlin DSL (settings.gradle.kts, build.gradle.kts and app/build.gradle.kts).
- Gradle: 8.0.
- Android Gradle Plugin: 8.0.2.
- Kotlin Gradle Plugin: 1.8.20.
- JDK: 17.
- minSdk: 29.
- compileSdk: 33.
- targetSdk: 33.

The package identifier must be a valid Java/Kotlin package. Do not put a plus sign or dotted sub-label inside one package segment.

## 3. File delivery workflow

- Prepare complete files for the user's local project.
- Deliver full file contents or verified downloadable files, not vague instructions to reconstruct code manually.
- When a file changes, deliver its complete current version unless the user explicitly requests a patch.
- Keep file paths and destination locations clear.
- Do not split code into arbitrary fragments or impose artificial line limits.
- If output is too large for one attachment, create organized downloadable files or an archive when supported.
- The user should only need to import/copy prepared files and run the project in their IDE.
- Distinguish files prepared, files delivered, files imported, and files actually built/tested.

## 4. Complete documentation

Keep the overall current state, not just the newest change:
- Project identity and selected configuration.
- Overall implementation status.
- Changes in the current session.
- Current local-project file tree, when known.
- Purpose of each relevant file.
- Confirmed game rules and mechanics.
- Planned features and their status.
- Tasks, bugs, causes, fixes and test results.
- Unresolved questions and decisions.
- Source files delivered to the user and delivery date.

Never invent local files or claim to know the user's local tree if it has not been supplied or inspected.

## 5. Preserve full rules

- Record the user's original rules fully.
- Do not shorten complex mechanics into vague summaries.
- Preserve conditions, costs, durations, exceptions, examples and edge cases.
- Distinguish implemented mechanics from confirmed designs, future ideas and unresolved details.
- Never invent missing rule details.
- Update the canonical rules document when the user clarifies a rule.

## 6. Code length and completeness

- Do not artificially limit code length.
- Do not split or omit code merely because a file is long.
- Create as many files and as much code as the feature reasonably requires.
- Prefer complete, coherent implementations over tiny patches that leave the project half-finished.
- Do not claim completion until files and integration are actually complete.

## 7. Source code and version tracking

- The latest delivered files for the user's local project are authoritative.
- GitHub may keep reference snapshots, but a repository snapshot must not silently override files already delivered.
- Before changing a previously delivered file, inspect its latest known version or ask for the user's newer local version if it may have changed.
- Record delivered file names, paths, versions and relevant changes.
- Do not rewrite unchanged files unnecessarily.

## 8. Preserve old files

- Do not delete a file simply because it has not changed for a long time.
- Do not delete a file simply because the current version does not appear to use it.
- Do not assume a file is obsolete based only on its name or age.
- Keep legacy files unless their purpose and safe removal are verified.
- Before deletion, explain the reason and preserve history.

## 9. Errors and testing

- Investigate errors instead of hiding them.
- Record exact diagnostics, likely/confirmed cause, files involved and fix.
- Do not claim code compiles or works on-device without an actual build/test result.
- Check related code paths for regressions after fixes.
- Keep a history of resolved issues.

## 10. Assets and copyright

- The assistant may prepare original app icons, chess piece artwork, sound effects and other resources as separate files.
- Record asset paths, formats, sources and licenses.
- Do not copy Chess.com's proprietary app icon, exact piece artwork, sound files or other protected assets without permission.
- Use original artwork with a similar broad visual direction, or assets with a license that permits the intended use.
- Do not claim an asset was installed on the user's device. The user performs the import step.
- Never replace an existing asset without checking where and how it is used.

## 11. User's role

- The user decides what the game should do and supplies design direction.
- The assistant handles implementation, file organization, code, documentation, debugging and preparing assets where tools permit.
- Do not repeatedly ask the user to perform technical work the assistant can do.
- Ask only when a missing design decision is genuinely necessary.
- Explain exactly what changed and what remains.

## 12. Git discipline

- Read the current branch/tree/files before making changes.
- Make focused commits with meaningful messages.
- Preserve Git history; do not force-reset or rewrite history as a cleanup shortcut.
- Do not overwrite concurrent changes without checking the latest branch state.
- Verify the resulting tree and commit after writing.

## 13. Completion checklist

- [ ] Current delivered source files are identified.
- [ ] Unchanged files were preserved.
- [ ] Documentation reflects the whole current state.
- [ ] Full file tree is documented where known.
- [ ] Rules, tasks and unresolved questions are current.
- [ ] Bugs and fixes are logged.
- [ ] Build/test claims are accurate.
- [ ] GitHub documentation commit is verified.
- [ ] User-facing files are delivered separately from the GitHub memory update.

## 14. Mandatory file paths in every code delivery

- Whenever code is delivered to the user, always include the exact destination path for every file, relative to the project root.
- Put the path immediately before or alongside that file's code/content, so it cannot be confused with another file.
- Example: `app/src/main/java/com/games/chesscomplus/MainActivity.kt`.
- For multiple files, provide a separate explicit path for each one; never give a collection of anonymous code blocks.
- For an archive, include the archive link and the complete project-relative file tree (or clearly identify the included files).
- Never invent a path. Ensure it matches the documented/current project structure, and mark proposed paths as proposed if the structure is not yet confirmed.
- This rule applies to every code handoff, including new files, replacements, patches and debugging fixes.

## 15. GitHub update and verification after every conversation turn

- After every user message and the assistant's corresponding response in this project conversation, update the GitHub project memory with any new information, decisions, requirements, code changes, errors, test results, corrections or status changes from that turn.
- Do not wait for a large milestone or the end of a development session.
- If a turn introduces no project-relevant change, still check the relevant current GitHub documentation and verify that it remains consistent; do not create a meaningless commit solely to create activity.
- After every GitHub write, verify the resulting commit and reread the changed file or otherwise confirm the committed content.
- Keep the complete project state, rules, file tree, task list and error history current, not merely the newest message.
- Explicitly record when local project state is unknown or differs from repository memory. Never silently assume GitHub matches the user's device.
- If GitHub access or a write fails, tell the user plainly; never claim an update succeeded when it did not.
- GitHub remains project memory. Updating it does not modify, build or install the user's local Android project.
