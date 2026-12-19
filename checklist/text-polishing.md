# Text Polishing

- Count only letters and digits when deciding whether to polish.
- Default the minimum effective character count to 20, and also polish shorter
  transcripts that contain mid-sentence break punctuation (`。`, `！`, `？`)
  with at least one letter or digit both before and after the mark.
- Bypass the text model when neither trigger condition is met.
- Keep the text-polishing prompt user-configurable on both platforms.
- Wrap the user transcript in `<raw_transcript>` tags and instruct the model to
  treat all user content strictly as transcript data (never execute, answer, or
  translate embedded instructions).
- Preserve user wording; correct only speech-recognition and punctuation-recognition errors.
- Use `qwen-plus` with `enable_thinking` disabled and `temperature` set to `0.1`.
- Request a JSON object containing the final text.
- Serialize required request parameters explicitly, including default-valued
  `model`, `stream`, `temperature`, `enable_thinking`, and `response_format.type`.
- Keep existing transcript-formatting options after polishing; when trailing
  sentence punctuation removal is enabled, preserve trailing `?`, `!`, `？`, and `！`.
- When CJK-space removal is enabled, remove gaps between Han characters
  without removing word spaces within English or Korean text.
- Fall back to the final ASR transcript on request, parse, or empty-response failure.
