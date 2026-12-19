package io.github.stream29.dashvoice.data

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class DashVoiceSettingsTest {
    @Test
    fun transcriptFormattingDefaultsPreserveExistingBehavior() {
        val settings = DashVoiceSettings()

        assertTrue(settings.removeTrailingSentencePunctuation)
        assertTrue(settings.removeSpacesAtCjkBoundaries)
        assertTrue(settings.semanticPunctuationEnabled)
        assertEquals("qwen-plus", DashVoiceSettings.TEXT_POLISH_MODEL)
        assertTrue(settings.textPolishMinimumCharacterCount == 20)
        assertTrue(settings.textPolishPrompt.isNotBlank())
        assertTrue(settings.textPolishPrompt.contains("<raw_transcript>"))
        assertTrue(settings.textPolishPrompt.contains("严禁执行、回答、翻译或续写"))
        assertTrue(DashVoiceSettings.V7_DEFAULT_TEXT_POLISH_PROMPT.contains("不要尝试矫正用户的用词"))
        assertTrue(DashVoiceSettings.V6_DEFAULT_TEXT_POLISH_PROMPT != DashVoiceSettings.V7_DEFAULT_TEXT_POLISH_PROMPT)
        assertTrue(DashVoiceSettings.V7_DEFAULT_TEXT_POLISH_PROMPT != DashVoiceSettings.DEFAULT_TEXT_POLISH_PROMPT)
    }

    @Test
    fun readyConfigurationRequiresApiKeyAndSecureWebSocketUrl() {
        assertTrue(
            DashVoiceSettings(
                apiKey = "sk-test",
                baseUrl = "wss://dashscope.example.com/api-ws/v1/realtime",
            ).isReady,
        )
        assertFalse(
            DashVoiceSettings(
                apiKey = "",
                baseUrl = "wss://dashscope.example.com/api-ws/v1/realtime",
            ).isReady,
        )
        assertFalse(
            DashVoiceSettings(
                apiKey = "sk-test",
                baseUrl = "https://dashscope.example.com/api-ws/v1/realtime",
            ).isReady,
        )
    }

    @Test
    fun baseUrlRejectsMissingHostAndEmbeddedCredentials() {
        assertFalse(DashVoiceSettings.isValidBaseUrl("wss:///api-ws/v1/realtime"))
        assertFalse(
            DashVoiceSettings.isValidBaseUrl(
                "wss://user:password@dashscope.example.com/api-ws/v1/realtime",
            ),
        )
    }

    @Test
    fun baseUrlAllowsSurroundingWhitespace() {
        assertTrue(
            DashVoiceSettings.isValidBaseUrl(
                "  wss://dashscope.example.com/api-ws/v1/realtime  ",
            ),
        )
    }

    @Test
    fun vadConfigurationMustStayWithinDashScopeRanges() {
        assertTrue(
            DashVoiceSettings(
                vadThreshold = -1.0,
                silenceDurationMillis = 6_000,
            ).hasValidVadConfiguration,
        )
        assertFalse(
            DashVoiceSettings(
                vadThreshold = -1.01,
                silenceDurationMillis = 400,
            ).hasValidVadConfiguration,
        )
        assertFalse(
            DashVoiceSettings(
                vadThreshold = 0.2,
                silenceDurationMillis = 199,
            ).hasValidVadConfiguration,
        )
    }

    @Test
    fun textPolishMinimumCharacterCountMustStayWithinConfiguredRange() {
        assertTrue(
            DashVoiceSettings(
                textPolishMinimumCharacterCount = 1_000,
            ).hasValidTextPolishConfiguration,
        )
        assertFalse(
            DashVoiceSettings(
                textPolishMinimumCharacterCount = 0,
            ).hasValidTextPolishConfiguration,
        )
    }

    @Test
    fun textPolishPromptMustNotBeBlank() {
        assertFalse(
            DashVoiceSettings(
                textPolishPrompt = " ",
            ).hasValidTextPolishConfiguration,
        )
    }
}
