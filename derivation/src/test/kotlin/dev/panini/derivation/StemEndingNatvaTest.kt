package dev.panini.derivation

import dev.panini.shiksha.toVarnas
import kotlin.test.*

class StemEndingNatvaTest {
    private val engine = SandhiEngine()
    private fun forms(left: String, right: String, stem: String) = engine.joinAll(listOf(
        SandhiEngine.Pada(DerivationTerm("l", left, TermKind.PRATIPADIKA)),
        SandhiEngine.Pada(DerivationTerm("r", right, TermKind.PRATIPADIKA, completedStem = stem.toVarnas()))),
        environments = setOf(DerivationalEnvironment.SAMASA_PURVAPADA))
        .withoutIndependentOptions().map(engine::render).toSet()

    @Test fun `a stem-final, num or ending n optionally takes nna (8_4_11)`() {
        assertEquals(setOf("माषवापिणौ", "माषवापिनौ"), forms("माष", "वापिनौ", "वापिन्"))
        assertEquals(setOf("माषवापाणि", "माषवापानि"), forms("माष", "वापानि", "वापान्"))
        assertEquals(setOf("व्रीहिवापेण", "व्रीहिवापेन"), forms("व्रीहि", "वापेन", "वाप"))
    }

    @Test fun `a one-vowel later member always takes nna (8_4_12)`() {
        assertEquals(setOf("वृत्रहणौ"), forms("वृत्र", "हनौ", "हन्"))
        assertEquals(setOf("क्षीरपाणि"), forms("क्षीर", "पानि", "पान्"))
        assertEquals(setOf("सुरापेण"), forms("सुरा", "पेन", "प"))
    }

    @Test fun `a later member with a k-class sound always takes nna (8_4_13)`() {
        assertEquals(setOf("वस्त्रयुगिणौ"), forms("वस्त्र", "युगिनौ", "युगिन्"))
        assertEquals(setOf("खरयुगाणि"), forms("खर", "युगानि", "युगान्"))
    }

    @Test fun `yuvan and the like keep n (varttika)`() {
        assertEquals(setOf("आर्ययूना"), forms("आर्य", "यूना", "यून्"))
    }

    @Test fun `a derived later member gives its own stem (padaFromDerivation)`() {
        val derived = SubantaEngine().derive(SubantaDerivationRequest("वापिन्", dev.panini.core.Vibhakti.PRATHAMA,
            dev.panini.core.Vacana.DVIVACANA, dev.panini.core.Linga.PUMS))
        val right = engine.padaFromDerivation(derived, "r")
        assertEquals("वापिन्".toVarnas(), right.term.completedStem)
        assertEquals(setOf("माषवापिणौ", "माषवापिनौ"), engine.joinAll(listOf(SandhiEngine.Pada(DerivationTerm("l", "माष", TermKind.PRATIPADIKA)), right),
            environments = setOf(DerivationalEnvironment.SAMASA_PURVAPADA)).withoutIndependentOptions().map(engine::render).toSet())
    }

    @Test fun `without the stem given nothing changes`() {
        assertTrue(engine.joinAll(listOf(SandhiEngine.Pada(DerivationTerm("l", "माष", TermKind.PRATIPADIKA)),
            SandhiEngine.Pada(DerivationTerm("r", "वापिनौ", TermKind.PRATIPADIKA))), environments = setOf(DerivationalEnvironment.SAMASA_PURVAPADA))
            .map(engine::render).all { "णौ" !in it })
    }
}

class InHanNiyamaTest {
    private fun form(stem: String, vibhakti: dev.panini.core.Vibhakti, vacana: dev.panini.core.Vacana,
        linga: dev.panini.core.Linga = dev.panini.core.Linga.PUMS) =
        SubantaEngine().derive(SubantaDerivationRequest(stem, vibhakti, vacana, linga)).final.surface

    @Test fun `in-stems lengthen only before shi and su (6_4_12, 6_4_13)`() {
        assertEquals("दण्डिनौ", form("दण्डिन्", dev.panini.core.Vibhakti.PRATHAMA, dev.panini.core.Vacana.DVIVACANA))
        assertEquals("दण्डिनः", form("दण्डिन्", dev.panini.core.Vibhakti.PRATHAMA, dev.panini.core.Vacana.BAHUVACANA))
        assertEquals("दण्डी", form("दण्डिन्", dev.panini.core.Vibhakti.PRATHAMA, dev.panini.core.Vacana.EKAVACANA))
        assertEquals("राजानौ", form("राजन्", dev.panini.core.Vibhakti.PRATHAMA, dev.panini.core.Vacana.DVIVACANA))
    }
}

class AtvasantaTest {
    private fun form(stem: String, vacana: dev.panini.core.Vacana, linga: dev.panini.core.Linga = dev.panini.core.Linga.PUMS) =
        SubantaEngine().derive(SubantaDerivationRequest(stem, dev.panini.core.Vibhakti.PRATHAMA, vacana, linga))

    @Test fun `an as-final non-dhatu stem lengthens its upadha before su (6_4_14)`() {
        assertEquals("सुमनाः", form("सुमनस्", dev.panini.core.Vacana.EKAVACANA).final.surface)
        assertEquals("अप्सराः", form("अप्सरस्", dev.panini.core.Vacana.EKAVACANA, dev.panini.core.Linga.STRI).final.surface)
        assertEquals("सुमनसौ", form("सुमनस्", dev.panini.core.Vacana.DVIVACANA).final.surface)
        assertEquals("पयः", form("पयस्", dev.panini.core.Vacana.EKAVACANA, dev.panini.core.Linga.NAPUMSAKA).final.surface)
    }

    @Test fun `a bare at spelling is not proof of atu (6_4_14)`() {
        // धावत् may be the शतृ of धाव् or have मतुप्, so it waits for its affix; गोमत् can only have मतुप्.
        assertTrue(form("धावत्", dev.panini.core.Vacana.EKAVACANA).applications.none { it.sutra == "6.4.14" })
    }
}

class AtuStemTest {
    private fun form(stem: String, suffix: String, vacana: dev.panini.core.Vacana = dev.panini.core.Vacana.EKAVACANA, voc: Boolean = false) =
        SubantaEngine().derive(SubantaDerivationRequest(stem, dev.panini.core.Vibhakti.PRATHAMA, vacana,
            sourceSuffixUpadeshas = setOf(suffix), sambodhana = voc)).final.surface

    @Test fun `atu stems take num and lengthen before su (7_1_70, 6_4_14)`() {
        assertEquals("गोमान्", form("गोमत्", "मतुँप्"))
        assertEquals("कृतवान्", form("कृतवत्", "क्तवतुँ"))
        assertEquals("भवान्", form("भवत्", "डवतुँ"))
        assertEquals("गोमन्तौ", form("गोमत्", "मतुँप्", dev.panini.core.Vacana.DVIVACANA))
        assertEquals("गोमन्", form("गोमत्", "मतुँप्", voc = true))
    }
}
