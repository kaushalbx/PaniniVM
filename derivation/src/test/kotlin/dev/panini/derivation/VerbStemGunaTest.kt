package dev.panini.derivation

import dev.panini.core.*
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Samjna
import kotlin.test.*

/** 7.3.86 before शप् and the forms found wrong beside it. */
class VerbStemGunaTest {
    private fun tin(id: String, l: Lakara = Lakara.LAT, v: Vacana = Vacana.EKAVACANA): Set<String> {
        val d = requireNotNull(DhatuPatha.find(id))
        return TingantaEngine().deriveAll(TingantaDerivationRequest(d.sourceSurface, lakara = l, vacana = v, gana = d.gana))
            .map { it.final.surface }.toSet()
    }
    private fun krt(d: String, s: Samjna) =
        KrdantaEngine().deriveAll(KrdantaDerivationRequest(dhatu = d, samjna = s)).map { it.final.surface }.toSet()
    private fun check(vararg pairs: Pair<String, String>) = pairs.forEach { (id, form) -> assertEquals(setOf(form), tin(id), id) }

    @Test fun `guna before shap, not before sha or shyan`() {
        check("01.0862" to "वर्तते", "01.0994" to "बोधति", "01.0847" to "रोचते", "01.0842" to "द्योतते", "01.1145" to "कर्षति")
        check("06.0006" to "कृषति", "06.0001" to "तुदति", "04.0068" to "बुध्यते", "04.0158" to "मेद्यति")
        check("01.0641" to "ष्ठीवति", "01.1143" to "पश्यति", "01.1043" to "गूहति", "01.0866" to "कल्पते")
    }

    @Test fun `nic before the it of tasi and sya`() {
        assertEquals(setOf("चोरयिता"), tin("10.0001", Lakara.LUT))
        assertEquals(setOf("कथयिष्यति"), tin("10.0389", Lakara.LRT))
        assertEquals(setOf("पारयिता"), tin("10.0022", Lakara.LUT))
        assertEquals(setOf("देविता"), tin("04.0001", Lakara.LUT))
    }

    @Test fun `juhotyadi and tanadi`() {
        check("03.0004" to "पिपर्ति", "03.0001" to "जुहोति")
        assertEquals(setOf("पिपूर्तः"), tin("03.0004", v = Vacana.DVIVACANA))
        assertEquals(setOf("होता"), tin("03.0001", Lakara.LUT))
        assertTrue("कुर्यात्" in tin("08.0010", Lakara.LING))
    }

    @Test fun `shr and dr shorten optionally in lit (7_4_12)`() {
        assertEquals(setOf("शशरुः", "शश्रुः"), tin("09.0021", Lakara.LIT, Vacana.BAHUVACANA))
        assertEquals(setOf("ददरुः", "दद्रुः"), tin("09.0026", Lakara.LIT, Vacana.BAHUVACANA))
    }

    @Test fun `upadhayam ca lengthens the stored short vowel (8_2_78)`() {
        check("01.0240" to "मूर्छति", "01.0651" to "तूर्वति", "01.0023" to "गूर्दते", "10.0180" to "गूर्दयति")
        assertEquals(setOf("मूर्त"), krt("मुर्छाँ", Samjna.KTA))
    }

    @Test fun `options of 1_2_26 and 7_2_28`() {
        assertEquals(setOf("लिखित्वा", "लेखित्वा"), krt("लिखँ", Samjna.KTVA))
        assertEquals(setOf("रुषित", "रुष्ट"), krt("रुषँ", Samjna.KTA))
        assertEquals(setOf("त्वरित", "तूर्ण"), krt("ञित्वराँ", Samjna.KTA))
    }

    @Test fun `ancu stems are known without provenance, tvac is not one`() {
        fun f(s: String, a: SupAffix) = SubantaEngine().derive(SubantaDerivationRequest(s, a.vibhakti, a.vacana)).final.surface
        assertEquals("प्राञ्चौ", f("प्राच्", SupAffix.AU))
        assertEquals("प्रतीचः", f("प्रत्यच्", SupAffix.SAS))
        assertEquals("प्रतीचाम्", f("प्रत्यच्", SupAffix.AM_6))
        assertEquals("अनूचा", f("अन्वच्", SupAffix.TA))
        assertEquals("तिरश्चः", f("तिर्यच्", SupAffix.SAS))
        assertEquals("प्रत्यग्भिः", f("प्रत्यच्", SupAffix.BHIS))
        assertEquals("त्वचौ", f("त्वच्", SupAffix.AU))
        assertEquals("राज्ञाम्", f("राजन्", SupAffix.AM_6))
    }
}
