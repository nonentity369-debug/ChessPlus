# Chess+ — mandatory development and collaboration rules

These rules are mandatory for every AI or human contributor working on Chess+.

## 1. GitHub is the project memory

- Use https://github.com/nonentity369-debug/ChessPlus as the persistent project record.
- Do not rely on chat history as the only place where a decision, rule, fix or task exists.
- At the end of every meaningful development session, update GitHub.
- The update must describe the whole current project state, not just the newest change.

## 2. Every update must be complete

After a development change, update all relevant documentation so the repository records:
- What the project is.
- What has already been implemented overall.
- What changed in this session.
- The complete current folder/file tree.
- The purpose of each relevant file.
- The latest current source code in the actual source files.
- All confirmed game rules, including original details.
- Planned features and their status.
- Current tasks.
- Bugs found, their causes, and fixes.
- Build and device test results.
- Unresolved questions and decisions.

Do not write a tiny "added X" note while leaving the overall project state outdated.

## 3. Preserve full rules; do not compress

- Record the user's original rules fully.
- Do not shorten complex mechanics into vague summaries.
- Preserve conditions, costs, durations, exceptions, examples and edge cases.
- Distinguish implemented mechanics from confirmed designs, future ideas and unresolved details.
- Never invent missing rule details.
- When the user clarifies a rule, update the canonical rules document.

## 4. Do not fear long code

- Do not artificially limit code length.
- Do not split or omit code merely because a file is long.
- Create as many files and as much code as the feature reasonably requires.
- Prefer complete, coherent implementations over tiny patches that leave the project half-finished.
- Do not tell the user that a solution is complete until the relevant files and integration are actually complete.

## 5. Source code must stay current

- The latest actual code belongs in the corresponding repository source files.
- Do not replace source code with pseudocode, summaries, or snippets.
- Before editing a file, read its current repository version.
- After editing, write the complete correct file content.
- Keep the repository's code and documentation synchronized.
- When a file was not changed, do not rewrite it unnecessarily.

## 6. Preserve old and unchanged files

- Do not delete a file simply because it has not changed for a long time.
- Do not delete a file simply because the current version does not appear to use it.
- Do not assume a file is obsolete based only on its name or age.
- Keep legacy files unless their purpose and safe removal are verified.
- Before any deletion, explain the reason and preserve history. Do not perform destructive cleanup as a substitute for organization.

## 7. Errors and testing

- Investigate errors instead of hiding them.
- Record the exact error, likely/confirmed cause, files involved and fix.
- Do not claim that code compiles or works on-device without an actual build/test result.
- After a fix, check related code paths for regressions.
- Keep a history of resolved issues.

## 8. File tree maintenance

- Keep `docs/FILE_TREE.md` accurate.
- Every added, moved or removed file must be reflected in the tree.
- Explain the purpose of each source/config/resource file.
- Do not omit files just because they are not central.

## 9. Assets and downloadable files

- The assistant may prepare project assets such as sound files and other resources for the user to download and install.
- Record asset paths, formats, sources and licenses where applicable.
- Do not claim an asset was installed on the user's device. The user performs the download/import step.
- Never replace an existing asset without checking where and how it is used.

## 10. User's role and communication

- The user decides what the game should do and supplies design direction.
- The assistant handles implementation, file organization, code, documentation, debugging and preparing assets where tools permit.
- Do not repeatedly ask the user to perform technical work that the assistant can do through the connected tools.
- Ask only when a missing design decision is genuinely necessary; do not guess.
- Explain exactly what changed and what still remains.

## 11. Git discipline

- Read the current branch/tree/files before making changes.
- Make focused commits with meaningful messages.
- Preserve Git history; do not force-reset or rewrite history as a cleanup shortcut.
- Do not overwrite concurrent changes without checking the latest branch state.
- Verify the resulting tree and commit after writing.

## 12. Session completion checklist

Before declaring a session complete:
- [ ] Current source files are saved in GitHub.
- [ ] Unchanged files were preserved.
- [ ] Full current file tree is documented.
- [ ] Overall implementation status is current.
- [ ] All relevant rules are recorded in full.
- [ ] Tasks and unresolved questions are current.
- [ ] Bugs and fixes are logged.
- [ ] Build/test claims are accurate.
- [ ] A commit was created and verified.
