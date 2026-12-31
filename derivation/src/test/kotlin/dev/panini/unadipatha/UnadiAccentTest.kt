package dev.panini.unadipatha

import dev.panini.derivation.WordAccent
import dev.panini.derivation.AccentType
import kotlin.test.Test
import kotlin.test.assertEquals

/** The accents of Uṇādi words, written from the accent sūtras and compared with the accents these words have in the Veda. */
class UnadiAccentTest {
    private val accent = WordAccent()

    private fun udatta(number: String, form: String): Int? = UnadiPatha.sutras.single { it.number == number }.let { sutra ->
        accent.unadi(sutra, sutra.words.first { it.form == form })?.word?.accents?.indexOfFirst { it != AccentType.ANUDATTA }
    }

    @Test fun `the its of the affix place the accent`() {
        val expected = listOf(
            // न् or ञ्: the first vowel (6.1.197).
            "1.3 दारु" to 0, "1.10 वसु" to 0, "1.18 मधु" to 0, "1.11 सिन्धु" to 0, "1.137 सोम" to 0, "1.137 धर्म" to 0, "1.149 अश्व" to 0, "1.149 विश्व" to 0,
            "1.154 राजन्" to 0, "1.154 वृषन्" to 0, "1.51 रुधिर" to 2, "1.9 अणु" to 0,
            // च्: the last (6.1.163), also where the sūtra itself says चित्, though the affix has न्.
            "1.45 महिष" to 2, "3.138 कुमार" to 2, "1.50 किल्बिष" to 2,
            // No it that counts: the first vowel of the affix (3.1.3).
            "1.1 वायु" to 1, "1.1 साधु" to 1, "1.1 आयु" to null, "1.23 पुरु" to 1, "1.24 गुरु" to 1, "1.28 पृथु" to 1, "1.71 ऋतु" to 1, "1.72 हेतु" to 1, "1.94 मरुत्" to 1,
            "1.142 धूम" to 1, "1.146 घर्म" to 1, "1.152 जिह्वा" to 1, "1.152 शेव" to 1, "3.91 जीमूत" to 1,
            // The sūtra names the udātta: 4.136, 5.20, 4.226.
            "4.136 सखि" to 0, "5.20 मुख" to 0, "4.226 सुतपस्" to 0,
            // After नञ् (6.2.2) and after another upapada (6.2.139).
            "1.156 अहन्" to 0, "1.6 कृकवाकु" to 2, "1.33 परशु" to 2,
            // ङीष् after षित्: पृथिवी.
            "1.148 पृथिवी" to 2,
        ).filter { it.second != null }
        assertEquals(expected.joinToString("\n") { "${it.first} ${it.second}" }, expected.joinToString("\n") { (word, _) -> word.split(" ").let { (n, form) -> "$word ${udatta(n, form)}" } })
    }

    @Test fun `every word has one accent, unless its affix is left open`() {
        val none = UnadiPatha.sutras.flatMap { sutra -> sutra.words.map { sutra to it } }.filter { (sutra, word) ->
            val made = accent.unadi(sutra, word)
            if (made == null) !sutra.niFormed(word) && ',' !in sutra.pratyaya else made.word.accents.count { it != AccentType.ANUDATTA } != 1
        }.map { (sutra, word) -> "${sutra.number} ${word.form}" }
        assertEquals(emptyList(), none)
    }
}
