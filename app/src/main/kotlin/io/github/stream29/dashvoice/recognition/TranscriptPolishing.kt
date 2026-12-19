package io.github.stream29.dashvoice.recognition

internal object TranscriptPolishing {
    private const val INTERNAL_BREAK_PUNCTUATION = "。！？"

    fun shouldPolish(
        transcript: String,
        minimumCharacterCount: Int,
    ): Boolean = effectiveCharacterCount(transcript) >= minimumCharacterCount ||
        hasInternalBreakPunctuation(transcript)

    fun effectiveCharacterCount(text: String): Int =
        text.count(Char::isLetterOrDigit)

    fun hasInternalBreakPunctuation(text: String): Boolean {
        var hasLetterOrDigitBefore = false
        var pendingBreak = false
        for (character in text) {
            when {
                character.isLetterOrDigit() -> {
                    if (pendingBreak) return true
                    hasLetterOrDigitBefore = true
                }

                character in INTERNAL_BREAK_PUNCTUATION && hasLetterOrDigitBefore -> {
                    pendingBreak = true
                }
            }
        }
        return false
    }
}
