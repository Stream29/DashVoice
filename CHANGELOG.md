# Changelog

## 0.1.2 — 2026-12-19

- Switch the post-recognition text-polishing model from `qwen-flash` to
  `qwen-plus` (`enable_thinking = false`, `temperature = 0.1`, 5-second timeout)
  and log empty-response fallbacks explicitly.
- Replace the default text-polishing prompt and wrap transcripts in
  `<raw_transcript>` tags to prevent embedded instructions from being executed
  or translated while fixing pause-induced mid-sentence punctuation and
  speech-recognition typos without over-editing.
- Trigger text polishing for short transcripts below the configured minimum
  character count when they contain mid-sentence break punctuation (`。`, `！`,
  `？`) with letters or digits on both sides.
- Preserve trailing question and exclamation marks (`?`, `!`, `？`, `！`) when
  trailing sentence punctuation removal is enabled.
- Add Room v7→v8 migration (`MIGRATION_7_8`) that upgrades only exact matches of
  previous default prompts while preserving custom prompts and other settings.
- Add unit tests for the updated request contract, short-utterance trigger,
  trailing punctuation preservation, and v7→v8 prompt migration.
- Increase Android `versionCode` to `3`; retain the existing signing identity.

## 0.1.1 — 2026-10-24

- Add configurable post-recognition text polishing while preserving the user's
  wording and falling back to the ASR transcript when polishing fails.
- Include required polishing request fields even when their values equal DTO
  defaults, fixing requests rejected for a missing model parameter.
- When CJK-space removal is enabled, remove whitespace between Han characters,
  including repeated and Unicode spaces, while preserving English and Korean
  word spaces and the formatting-off behavior.
- Add regression tests for the polishing request contract and text normalization.
- Increase Android `versionCode` to `2`; retain the existing signing identity.

The original intermittent input-engine failure after returning from voice input
has not been reproduced or resolved. This release does not claim to fix it or
establish the origin of every reported spacing event.

## 0.1.0 — 2026-08-11

- Initial published Android voice-input release.
