# File tree and delivery status

## Local project starter delivered to user
Archive: `chess_com_plus_starter.zip`

```text
chess_com_plus/
├── settings.gradle.kts
├── build.gradle.kts
├── gradle.properties
├── gradle/
│   └── wrapper/
│       └── gradle-wrapper.properties
├── README_FIRST.txt
└── app/
    ├── build.gradle.kts
    └── src/main/
        ├── AndroidManifest.xml
        ├── java/com/games/chesscomplus/
        │   └── MainActivity.kt
        └── res/
            ├── layout/
            │   └── activity_main.xml
            └── values/
                ├── colors.xml
                ├── strings.xml
                └── themes.xml
```

## Planned architecture (not yet implemented)
The following is a proposed organization for the full application, not a claim that these files already exist:

```text
app/src/main/
├── AndroidManifest.xml
├── java/com/games/chesscomplus/
│   ├── MainActivity.kt
│   ├── navigation/
│   ├── ui/
│   │   ├── home/
│   │   ├── game/
│   │   ├── mods/
│   │   ├── online/
│   │   ├── settings/
│   │   ├── analysis/
│   │   └── profile/
│   ├── chess/
│   │   ├── model/
│   │   ├── rules/
│   │   ├── notation/
│   │   └── engine/
│   ├── multiplayer/
│   │   ├── discovery/
│   │   ├── host/
│   │   └── protocol/
│   ├── mods/
│   │   ├── api/
│   │   └── jojo/
│   ├── analysis/
│   ├── audio/
│   └── data/
└── res/
    ├── layout/
    ├── drawable/
    ├── mipmap-*/
    ├── raw/
    ├── values/
    └── xml/
```

## Delivery notes
- Starter archive contains 12 files.
- `gradle-wrapper.jar` is not included.
- Starter menu and local-game placeholder only.
- No full chess implementation exists yet.
- Latest user-reported build failed at Android resource linking; exact local cause is not yet identified.
- Build status: no successful build verified.

## Repository memory
Legacy Java/Groovy prototype files remain historical references. Do not silently delete or overwrite them.
