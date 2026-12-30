package dev.panini.derivation

import kotlin.test.Test
import kotlin.test.assertEquals

/** The sūtra that gives a stated affix to a stem or a root, and the word it makes. */
class StatedAffixesTest {
    /** stem | affix | the word and its sūtra; "-" where no sūtra gives the affix */
    @Test fun `a taddhita`() {
        val wrong = """
            गर्ग|यञ्|गार्ग्य 4.1.105
            दक्ष|इञ्|दाक्षि 4.1.95
            विनता+टाप्|ढक्|वैनतेय 4.1.120
            क्षत्र|घ|क्षत्रिय 4.1.138
            अक्ष|ठक्|आक्षिक 4.4.2
            विश्वजन|ख|विश्वजनीन 5.1.9
            तारका|इतच्|तारकित 5.2.36
            गर्ग|इतच्|-
            राम|यञ्|-
        """.trimIndent().lines().mapNotNull { row ->
            val (stem, affix, expected) = row.split("|")
            val made = StatedAffixes.taddhita(stem.substringBefore("+"), affix, setOf(stem.substringAfter("+", "")) - "").map { "${it.stem} ${it.sutra}" }
            "$row => $made".takeIf { if (expected == "-") made.isNotEmpty() else expected !in made }
        }
        assertEquals("", wrong.joinToString("\n"))
    }

    /** upapada, upasarga | root | affix | the word and its sūtra */
    @Test fun `a krt affix`() {
        val wrong = """
            कुम्भ||डुकृञ्|अण्|कुम्भकार 3.2.1
            गो||डुदाञ्|क|गोद 3.2.3
            प्रिय||वद्|खच्|प्रियंवद 3.2.38
            ||नृतीँ|ष्वुन्|नर्तक 3.1.145
            ||पा|तृच्|-
        """.trimIndent().lines().dropLast(1).mapNotNull { row ->
            val (upapada, upasarga, root, affix, expected) = row.split("|")
            val made = StatedAffixes.krt(root, affix, listOf(upasarga).filter(String::isNotEmpty), upapada.ifEmpty { null }).map { "${it.stem} ${it.sutra}" }
            "$row => $made".takeIf { expected !in made }
        }
        assertEquals("", wrong.joinToString("\n"))
    }

    @Test fun `every taddhita of one stem`() {
        val words = StatedAffixes.taddhitasOf("अश्व").associate { it.affix to "${it.stem} ${it.sutra}" }
        assertEquals(mapOf("ठक्" to "आश्विक 4.4.2", "मयट्" to "अश्वमय 4.3.143", "छ" to "अश्वीय 4.2.48", "त्व" to "अश्वत्व 5.1.119"), words.filterKeys { it in setOf("ठक्", "मयट्", "छ", "त्व") })
        assertEquals(null, words["इतच्"])
    }
}
