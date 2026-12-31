package dev.panini.derivation

import dev.panini.core.SamasaType
import dev.panini.core.Linga
import dev.panini.core.Vacana
import dev.panini.core.Vibhakti
import kotlin.test.Test
import kotlin.test.assertEquals

/** 1.1.28 विभाषा दिक्समासे बहुव्रीहौ, with the Kāśikā's examples: the north-east, a bahuvrīhi of two quarters, may be a pronoun. */
class DikSamasaTest {
    private fun forms(stem: String, vibhakti: Vibhakti, situations: Set<DerivationalEnvironment>) = SubantaEngine().deriveAll(SubantaDerivationRequest(
        stem, vibhakti, Vacana.EKAVACANA, Linga.STRI, NominalStemFormation.AP, compoundHeadUpadesha = "पूर्व", samasaType = SamasaType.BAHUVRIHI, environments = situations,
        lexicalUses = setOf(dev.panini.shiksha.LexicalUse.RELATIVE_POSITION))).withoutIndependentOptions().map { it.final.surface }.toSet()

    @Test fun `it is a pronoun or not`() {
        val quarter = setOf(DerivationalEnvironment.DIK_SAMASA)
        assertEquals(setOf("उत्तरपूर्वस्यै", "उत्तरपूर्वायै"), forms("उत्तरपूर्वा", Vibhakti.CHATURTHI, quarter))
        assertEquals(setOf("दक्षिणपूर्वस्यै", "दक्षिणपूर्वायै"), forms("दक्षिणपूर्वा", Vibhakti.CHATURTHI, quarter))
    }

    /** 1.1.29 न बहुव्रीहौ: any other bahuvrīhi is none. */
    @Test fun `another bahuvrihi is no pronoun`() = assertEquals(setOf("उत्तरपूर्वायै"), forms("उत्तरपूर्वा", Vibhakti.CHATURTHI, emptySet()))
}
