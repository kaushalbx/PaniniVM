package dev.panini.derivation

import dev.panini.core.*
import dev.panini.shiksha.Samjna
import kotlin.test.*

/** The niṣṭhā न (8.2.42–8.2.44, 8.2.56–57) with the rules that feed it: 6.1.16, 6.4.19–21, 7.1.100, 7.1.102, 7.2.11, 7.2.16. */
class NisthaTest {
    private fun krt(d: String, s: Samjna = Samjna.KTA) =
        KrdantaEngine().deriveAll(KrdantaDerivationRequest(dhatu = d, samjna = s)).map { it.final.surface }.toSet()
    private fun tin(d: String, l: Lakara = Lakara.LAT, v: Vacana = Vacana.EKAVACANA) =
        TingantaEngine().derive(TingantaDerivationRequest(d, vacana = v, lakara = l)).final.surface
    private fun check(vararg pairs: Pair<String, String>) = pairs.forEach { (d, form) -> assertEquals(setOf(form), krt(d), d) }

    @Test fun `after r and d (8_2_42), but not those of 8_2_57`() {
        check("भिदिँर्" to "भिन्न", "षदॢँ" to "सन्न", "कॄ" to "कीर्ण", "तॄ" to "तीर्ण", "पूरीँ" to "पूर्ण", "ञिमिदाँ" to "मिन्न")
        check("मदीँ" to "मत्त", "पॄ" to "पूर्त", "ध्यै" to "ध्यात", "डुकृञ्" to "कृत", "पठँ" to "पठित")
        assertEquals(setOf("भित्ति"), krt("भिदिँर्", Samjna.KTIN))
    }

    @Test fun `after yan-containing aa roots (8_2_43) and lvadi (8_2_44)`() {
        check("ग्लै" to "ग्लान", "द्रा" to "द्राण", "लूञ्" to "लून", "ज्या" to "जीन", "पूञ्" to "पूत")
    }

    @Test fun `optionally after nud and the rest (8_2_56)`() {
        assertEquals(setOf("नुन्न", "नुत्त"), krt("णुदँ"))
        assertEquals(setOf("त्राण", "त्रात"), krt("त्रैङ्"))
        assertEquals(setOf("ह्रीण", "ह्रीत"), krt("ह्री"))
    }

    @Test fun `no it before kit after shri and uk-final roots (7_2_11)`() {
        check("यु" to "युत", "श्रिञ्" to "श्रित")
        assertEquals(setOf("तीर्त्वा"), krt("तॄ", Samjna.KTVA))
        assertEquals(setOf("लूत्वा"), krt("लूञ्", Samjna.KTVA))
    }

    @Test fun `chh and v before jhaladi kngit (6_4_19 to 6_4_21)`() {
        check("प्रछँ" to "पृष्ट", "षिवुँ" to "स्यूत", "स्रिवुँ" to "स्रूत", "तुर्वीँ" to "तूर्ण", "मुर्छाँ" to "मूर्त")
        // 8.2.49: द्यूत only when the wish to win is meant; otherwise द्यून.
        assertEquals(setOf("द्यूत"), KrdantaEngine().deriveAll(KrdantaDerivationRequest("दिवुँ", Samjna.KTA,
            environments = setOf(DerivationalEnvironment.VIJIGISHA))).map { it.final.surface }.toSet())
        assertEquals(setOf("देवित्वा", "द्यूत्वा"), krt("दिवुँ", Samjna.KTVA))
        assertEquals(setOf("प्रष्टृ"), krt("प्रछँ", Samjna.TRC))
    }

    @Test fun `samprasarana of 6_1_16`() {
        check("व्यधँ" to "विद्ध", "व्यचँ" to "विचित", "वशँ" to "उशित", "ओँव्रस्चूँ" to "वृक्ण")
        assertEquals("विध्यति", tin("व्यध्"))
        assertEquals("विविधुः", tin("व्यध्", Lakara.LIT, Vacana.BAHUVACANA))
        assertEquals("उशन्ति", tin("वश्", v = Vacana.BAHUVACANA))
        assertEquals("वृश्चति", tin("ओँव्रस्चूँ"))
        assertEquals("जिनाति", tin("ज्या"))
    }

    @Test fun `hali ca and pvadi shortening`() {
        assertEquals("सीव्यति", tin("सिव्"))
        assertEquals("दीव्यति", tin("दिव्"))
        assertEquals("लुनाति", tin("लूञ्"))
        assertEquals("पुनाति", tin("पूञ्"))
        assertEquals("कुर्मः", TingantaEngine().derive(TingantaDerivationRequest("डुकृञ्", vacana = Vacana.BAHUVACANA,
            purusha = Purusha.UTTAMA, pada = PadaType.PARASMAIPADA)).final.surface)
    }
}
