package dev.panini.plugin.typing

import kotlin.test.Test
import kotlin.test.assertEquals

class RomanSanskritTest {
    @Test fun `Harvard-Kyoto gives Devanagari`() {
        mapOf("rAma" to "राम", "kRSNa" to "कृष्ण", "saMskRtam" to "संस्कृतम्", "su~" to "सुँ", "Nic" to "णिच्", "aSTan" to "अष्टन्", "phalaiH" to "फलैः",
            "kauzala" to "कौशल", "ghaTa" to "घट", "kxpta".replace("x", "lR") to "कॢप्त", "|" to "।", "||" to "॥", "jJAna" to "ज्ञान", "asa~ + laT" to "असँ + लट्")
            .forEach { (roman, written) -> assertEquals(written, RomanSanskrit.toDevanagari(roman), roman) }
    }

    @Test fun `IAST is read and written`() {
        mapOf("rāma" to "राम", "kṛṣṇa" to "कृष्ण", "saṃskṛtam" to "संस्कृतम्", "ṭhakkura" to "ठक्कुर", "jñāna" to "ज्ञान", "śabdaḥ" to "शब्दः").forEach { (iast, written) ->
            assertEquals(written, RomanSanskrit.toDevanagari(iast))
            assertEquals(iast, RomanSanskrit.toIast(written))
        }
        assertEquals("kasetra".replace("kase", "kse"), RomanSanskrit.toPlainLatin("क्षेत्र"))
    }
}
