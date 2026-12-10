package dev.panini.derivation

import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Samjna
import kotlin.test.*

class SutKaratauTest {
    private val engine = SandhiEngine()
    private val kr = DhatuPatha.findOneByUpadesha("डुकृञ्")!!.id
    private fun prefix(surface: String) = SandhiEngine.Pada(
        DerivationTerm("p", surface, TermKind.PRATIPADIKA, upadesha = surface), samjnas = setOf(Samjna.UPASARGA))
    private fun verb(surface: String) = SandhiEngine.Pada(
        DerivationTerm("v", surface, TermKind.PRATIPADIKA, upadesha = surface, sourceDhatuId = kr))
    private fun forms(left: String, right: String, vararg senses: DerivationalEnvironment) =
        engine.joinAll(listOf(prefix(left), verb(right)), environments = senses.toSet() + DerivationalEnvironment.KRIYAYOGA)
            .withoutIndependentOptions().map(engine::render).toSet()

    @Test fun `sam takes sut and then ru, its s optionally dropped (6_1_137, 8_3_5, bhashya)`() {
        val forms = forms("सम्", "करोति", DerivationalEnvironment.BHUSHANA)
        assertEquals(setOf("संस्स्करोति", "सँस्स्करोति", "संस्करोति", "सँस्करोति"), forms)
    }

    @Test fun `pari takes sut which becomes ssa (6_1_137, 8_3_70)`() {
        assertEquals(setOf("परिष्करोति"), forms("परि", "करोति", DerivationalEnvironment.BHUSHANA))
    }

    @Test fun `upa takes sut in the senses of 6_1_139`() {
        assertEquals(setOf("उपस्करोति"), forms("उप", "करोति", DerivationalEnvironment.PRATIYATNA_VAIKRTA_VAKYADHYAHARA))
    }

    @Test fun `no sut without the sense`() {
        assertEquals(setOf("उपकरोति"), forms("उप", "करोति"))
        assertFalse(forms("परि", "करोति", DerivationalEnvironment.PRATIYATNA_VAIKRTA_VAKYADHYAHARA).any { "ष्क" in it })
    }
}
