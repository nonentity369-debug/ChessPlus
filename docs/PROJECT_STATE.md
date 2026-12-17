# Project state

## Current configuration
- Project: chess.com+
- App label: Шахматы+
- Intended package: com.games.chesscomplus
- Kotlin, Android XML Views, XML Activity, Kotlin DSL
- Gradle 8.0, AGP 8.0.2, Kotlin plugin 1.8.20, JDK 17
- minSdk 29, compileSdk 33, targetSdk 33

## Delivered starter snapshot
A first local-project starter archive was prepared and delivered in the conversation as `chess_com_plus_starter.zip`.
It contains 12 files: Gradle Kotlin DSL configuration, wrapper properties, manifest, MainActivity, one XML layout, colors, strings, theme and a readme.
The starter shows a green main menu with Local Game, Online and Mods buttons. Local Game opens a placeholder screen; Online and Mods show development notices.

## Latest user-reported build result (2026-12-17)
The user's Android IDE ran a Gradle debug build. SDK Platform 33 was installed successfully and Gradle configuration/resource processing started, but the build failed at `:app:processDebugResources`.

Reported resource-linking errors:
- Missing `color/colorPrimary`
- Missing `color/colorPrimaryDark`
- Missing `color/colorAccent`
- Missing `style/Theme.AppCompat.Light.DarkActionBar`
- Missing theme attributes `colorPrimary`, `colorPrimaryDark` and `colorAccent`

The user also reported warnings about experimental `android.aapt2FromMavenOverride=/usr/bin/aapt2` and SDK XML version 4 being encountered by tooling that understands up to version 3. These warnings were not the reported fatal cause.

## Repository/local-project mismatch discovered during debugging
GitHub main branch currently contains these values:
- `app/src/main/res/values/colors.xml` defines `app_background`, `panel_background`, `panel_elevated`, `accent_green`, `board_light`, `board_dark`, `text_primary`, `text_secondary`.
- `app/src/main/res/values/strings.xml` defines app_name as Шахматы+.
- `app/src/main/res/values/styles.xml` defines `AppTheme` with parent `@android:style/Theme.Material.NoActionBar`, and does not reference AppCompat.
- `app/src/main/AndroidManifest.xml` references `@style/AppTheme` and declares activity `com.games.chessplus.MainActivity`.
- The intended current package from the agreed project configuration is `com.games.chesscomplus`.
- No `app/src/main/res/values/themes.xml` was found in the repository at the time of inspection.
- No repository file search result for `Theme.AppCompat.Light.DarkActionBar` was returned.

Therefore the user's local build error does not match the currently inspected GitHub versions of styles.xml and manifest. The exact local file(s) causing the AppCompat reference have not yet been identified. Do not prescribe a final resource fix until the source of the local AppCompat theme reference and color references is identified. Likely candidates include a local `styles.xml`, another values resource file, a stale/generated resource, or a different local project snapshot. This is not yet confirmed.

## Important limitations
- This is only an application scaffold, not a playable chess game.
- Chessboard, pieces, legal move engine, clocks, AI, online play and mod framework are not implemented.
- The archive does not include `gradle-wrapper.jar`.
- No successful Android build or device test has been verified.
- The archive is for the user's local IDE. GitHub remains project memory, not the user's build workspace.
- The GitHub repository currently contains a package/theme mismatch with the intended starter configuration and must be reconciled carefully against the actual files delivered to the user. Do not overwrite local changes based only on repository state.

## Next actions
1. Identify the exact local resource file referencing AppCompat and the missing color/attribute names.
2. Provide complete corrected files with exact project-relative paths.
3. Reconcile GitHub source/reference files with the actual starter files delivered, preserving legacy history and not claiming they are installed locally.
4. Implement the actual local chess screen and rules engine, then add settings, AI, online and mods in staged increments.
