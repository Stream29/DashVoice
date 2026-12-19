package io.github.stream29.dashvoice.recognition

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class TranscriptPolishingTest {
    @Test
    fun effectiveCharacterCountExcludesWhitespaceAndPunctuation() {
        assertEquals(
            20,
            TranscriptPolishing.effectiveCharacterCount("这是一段刚好二十个有效字符的输入，用来测试！"),
        )
    }

    @Test
    fun polishingStartsAtTheConfiguredThreshold() {
        assertTrue(
            TranscriptPolishing.shouldPolish(
                transcript = "这是一段刚好二十个有效字符的输入，用来测试！",
                minimumCharacterCount = 20,
            ),
        )
        assertFalse(
            TranscriptPolishing.shouldPolish(
                transcript = "这是一段十九个有效字符的输入用来测试吧",
                minimumCharacterCount = 20,
            ),
        )
        assertFalse(
            TranscriptPolishing.shouldPolish(
                transcript = "短句",
                minimumCharacterCount = 20,
            ),
        )
    }

    @Test
    fun shortTranscriptWithInternalBreakPunctuationTriggersPolishing() {
        assertTrue(TranscriptPolishing.shouldPolish("失败通知待。信息", 20))
        assertTrue(TranscriptPolishing.shouldPolish("为什么需要加这两个新的？commit类型", 20))
        assertTrue(TranscriptPolishing.shouldPolish("你看完了吗？我还没有", 20))
        assertTrue(TranscriptPolishing.shouldPolish("太快了！停一下", 20))
    }

    @Test
    fun shortTranscriptWithoutInternalBreakPunctuationSkipsPolishing() {
        assertFalse(TranscriptPolishing.shouldPolish("拆成两件事也有成本吗？", 20))
        assertFalse(TranscriptPolishing.shouldPolish("好的？！", 20))
        assertFalse(TranscriptPolishing.shouldPolish("“真的吗？”", 20))
        assertFalse(TranscriptPolishing.shouldPolish("。开头句号", 20))
        assertFalse(TranscriptPolishing.shouldPolish("那我们开始测吧", 20))
    }
}
