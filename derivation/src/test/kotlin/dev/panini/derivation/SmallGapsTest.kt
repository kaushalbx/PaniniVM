package dev.panini.derivation

import dev.panini.core.Linga
import dev.panini.core.Vacana
import dev.panini.core.Vibhakti
import dev.panini.shiksha.Samjna
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFails

/** Forms the Kāśikā gives for the gaps that were left after 8.2 and यङ्लुक्. */
class SmallGapsTest {
    private val vedic = setOf(DerivationalEnvironment.CHANDAS)
    private fun pada(id: String, surface: String) = SandhiEngine.Pada(DerivationTerm(id, surface, TermKind.PRATIPADIKA, upadesha = surface))

    @Test fun `bha forms of kvasu stems (6_4_131)`() {
        val krt = KrdantaEngine()
        fun shas(dhatu: String) = krt.deriveAll(KrdantaDerivationRequest(dhatu, Samjna.KVASU)).map { stem ->
            SubantaEngine().derive(SubantaDerivationRequest(stem.final.surface, Vibhakti.TRTIYA, Vacana.EKAVACANA, Linga.PUMS,
                sourceDhatuId = stem.final.terms.firstNotNullOf { it.sourceDhatuId }, sourceSuffixUpadeshas = setOf("क्वसुँ"))).final.surface }.toSet()
        assertEquals(setOf("शिश्रियुषा"), shas("श्रिञ्"))
        assertEquals(setOf("निन्युषा"), shas("णीञ्"))
        assertEquals(setOf("जग्मुषा"), shas("गमॢँ"))
        assertEquals(setOf("जघ्नुषा"), shas("हनँ"))
        assertEquals(setOf("शुश्रुवुषा"), shas("श्रु"))
        assertEquals(setOf("चक्रुषा"), shas("डुकृञ्"))
        assertEquals(setOf("पपुषा"), shas("पा"))
        assertEquals(setOf("पेचुषा"), shas("डुपचँष्"))
        assertEquals(setOf("बभूवुषा"), shas("भू"))
    }

    @Test fun `vartikas on 8_2_17`() {
        fun tarap(stem: String, env: Set<DerivationalEnvironment>) = TaddhitaEngine().derive(stem, Samjna.TARAP, env).final.surface
        assertEquals("भूरिदावत्तर", tarap("भूरिदावन्", vedic))
        assertEquals("रथीतर", tarap("रथिन्", vedic))
        assertEquals("रथितर", tarap("रथिन्", emptySet()))
    }

    @Test fun `vartikas on 8_2_70`() {
        val sandhi = SandhiEngine()
        fun both(left: String, right: String, rule: String) = (0..1).map { choice ->
            sandhi.join(pada("l", left), pada("r", right), DerivationConfig(alternativeChoices = mapOf(rule to choice))).final.surface }
        assertEquals(listOf("प्रचेतो राजन्", "प्रचेता राजन्"), both("प्रचेतस्", "राजन्", "8.2.66").map { it.replace("राजन्", " राजन्").replace("  ", " ") })
        assertEquals(listOf("अहᳶपति", "अहर्पति"), both("अहर्", "पति", "8.3.15"))
        assertEquals(listOf("गीᳶपति", "गीर्पति"), both("गीर्", "पति", "8.3.15"))
        assertFails { both("पुनर्", "पति", "8.3.15") } // only अहर्, गीर्, धूर् have the option
    }

    @Test fun `a root that is only named keeps its form`() {
        // अजेः in 2.4.56 itself: the इक् that names a root is no occasion for the वी that the sūtra teaches.
        fun name(dhatu: String) = KrdantaEngine().derive(KrdantaDerivationRequest(dhatu, Samjna.IK_PRATYAYA)).final.surface
        assertEquals("अजि", name("अजँ")); assertEquals("असि", name("02.0060"))
    }

    @Test fun `shtutva does not reach inside a finished word (8_4_41)`() {
        val sandhi = SandhiEngine()
        fun join(left: String, right: String) = sandhi.join(pada("l", left), pada("r", right)).final.surface.replace(" ", "")
        assertEquals("तुमुन्ण्वुलौक्रिया", join("तुमुन्ण्वुलौ", "क्रिया")); assertEquals("दाण्दृश्यत्र", join("दाण्दृशि", "अत्र"))
        assertEquals("अन्नाण्णः", join("अन्नात्", "णः"))
    }
}
