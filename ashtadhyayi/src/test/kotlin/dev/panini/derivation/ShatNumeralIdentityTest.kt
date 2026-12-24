package dev.panini.derivation

import dev.panini.ashtadhyayi.adhyaya1.pada1.SnantaSatSutra
import dev.panini.shiksha.Samjna
import kotlin.test.Test
import kotlin.test.assertEquals

/** 1.1.24 ष्णान्ता षट्: a numeral in ष् or न् is षट्, told by its ending. */
class ShatNumeralIdentityTest {
    private fun isShat(word: String, samjnas: Set<SamjnaAssignment> = emptySet()) =
        SnantaSatSutra.matches(DerivationState(listOf(DerivationTerm("stem", word, TermKind.PRATIPADIKA)), samjnas = samjnas))

    @Test fun `numerals in ष् and न् are षट् and others are not`() {
        for (word in listOf("पञ्चन्", "षष्", "सप्तन्", "अष्टन्", "नवन्", "दशन्", "एकादशन्", "द्वादशन्", "त्रयोदशन्", "चतुर्दशन्", "पञ्चदशन्",
            "षोडशन्", "सप्तदशन्", "अष्टादशन्", "नवदशन्")) assertEquals(true, isShat(word), word)
        for (word in listOf("एक", "त्रि", "चतुर्", "विंशति", "त्रिंशत्", "शत", "राजन्", "द्विष्", "प्रियदशन्", "प्रियपञ्चन्", "षोडश"))
            assertEquals(false, isShat(word), word)
    }

    @Test fun `a stem named सङ्ख्या needs only the ending`() {
        assertEquals(true, isShat("प्रियपञ्चन्", setOf(SamjnaAssignment("stem", Samjna.SANKHYA))))
        assertEquals(false, isShat("कति", setOf(SamjnaAssignment("stem", Samjna.SANKHYA))))
    }
}
