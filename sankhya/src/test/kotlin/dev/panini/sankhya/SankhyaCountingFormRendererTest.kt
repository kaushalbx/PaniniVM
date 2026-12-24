package dev.panini.sankhya

import kotlin.test.Test
import kotlin.test.assertEquals

class SankhyaCountingFormRendererTest {
    @Test
    fun `renders VM counting forms without pretending to derive a sup paradigm`() {
        val renderer = SankhyaCountingFormRenderer()
        val expected = mapOf(
            0L to "शून्यम्",
            2L to "द्वे",
            3L to "त्रीणि",
            4L to "चत्वारि",
            5L to "पञ्च",
            6L to "षट्",
            10L to "दश",
            16L to "षोडश",
            20L to "विंशतिः",
            30L to "त्रिंशत्",
            42L to "द्वाचत्वारिंशत्",
            60L to "षष्टिः",
            82L to "द्व्यशीतिः",
            100L to "शतम्",
            24L to "चतुर्विंशतिः",
            34L to "चतुस्त्रिंशत्",
            44L to "चतुश्चत्वारिंशत्",
            54L to "चतुष्पञ्चाशत्",
            64L to "चतुःषष्टिः",
            74L to "चतुःसप्ततिः",
            84L to "चतुरशीतिः",
            93L to "त्रयोनवतिः",
            94L to "चतुर्नवतिः",
            124L to "चतुर्विंशत्यधिकशतम्",
            10_000_000L to "कोटिः",
        )

        expected.forEach { (value, surface) ->
            assertEquals(surface, renderer.render(value), "$value")
        }
    }

    @Test
    fun `renderSankhyaResult automatically initializes SankhyaCountingFormRenderer fallback`() {
        dev.panini.execution.SankhyaResultRenderer.defaultRenderer = dev.panini.execution.SankhyaResultRenderer { null }
        assertEquals("पञ्चदश", dev.panini.execution.renderSankhyaResult(15L))
        assertEquals("शून्यम्", dev.panini.execution.renderSankhyaResult(0L))
        assertEquals("एकम्", dev.panini.execution.renderSankhyaResult(1L))
        assertEquals("द्वे", dev.panini.execution.renderSankhyaResult(2L))
    }
}
