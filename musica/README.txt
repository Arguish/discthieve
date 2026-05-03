Put your audio files here (subfolders are supported) and run:

  ./gradlew generateDiscs

Supported input formats:
- .ogg (no conversion)
- .mp3, .flac, .wav, .m4a, .aac, .opus (auto-converted to .ogg)

Important:
- For non-.ogg formats, ffmpeg must be installed and available in PATH.
- Converted files are temporary and created under build/tmp/generateDiscs-converted.

Required metadata tags per file (recommended):
- TITLE
- ARTIST

Fallback behavior:
- If TITLE is missing, task tries to parse filename as "Artist - Title.ogg".
- If ARTIST is missing, description uses title only.

Normalization behavior:
- IDs are normalized to lowercase snake_case and filesystem-safe names.
- The task normalizes accents, uncommon spaces, em/en dashes, and punctuation.
- ID priority: TITLE tag -> parsed filename title -> whole filename.
- If no ASCII-safe token can be derived, fallback ID is track_N.
- Existing generated IDs are preserved when display name matches, to avoid duplicates.

The task auto-generates/updates:
- elements/*.mod.json
- discthieve.mcreator
- src/main/resources/assets/discthieve/sounds/*.ogg
- src/main/resources/assets/discthieve/sounds.json
- src/main/resources/assets/discthieve/lang/en_us.json
- src/main/resources/assets/discthieve/models/item/*.json
- src/main/resources/data/discthieve/jukebox_song/*.json
- src/main/resources/data/discthieve/loot_table/entities/discs_loot.json

Sync behavior (important):
- generateDiscs works in sync mode against current files under musica.
- If a source song is removed from musica and you run generateDiscs again, its generated assets are removed automatically.
- Auto-clean includes generated entries in sounds.json, jukebox_song, models/item, loot table entries, generated element files, and copied .ogg under assets/discthieve/sounds.
- Built-in/original MCreator content (the items/sounds already registered by MCreator Java files) is not deleted by this cleanup.
- Renaming/moving a song can be interpreted as remove + add if metadata/derived ID changes.

Practical recommendation:
- After adding/removing many songs, run:
  ./gradlew generateDiscs
  ./gradlew clean build
