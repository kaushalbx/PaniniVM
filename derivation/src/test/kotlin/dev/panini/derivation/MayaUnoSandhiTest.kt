package dev.panini.derivation

import dev.panini.shiksha.Samjna
import kotlin.test.*

class MayaUnoSandhiTest {
    private val engine = SandhiEngine()
    private fun pada(id: String, surface: String, vararg samjnas: Samjna) =
        SandhiEngine.Pada(DerivationTerm(id, surface, TermKind.PRATIPADIKA, upadesha = surface), samjnas = samjnas.toSet())
    private fun forms(vararg padas: SandhiEngine.Pada) = engine.joinAll(padas.toList()).withoutIndependentOptions().map(engine::render).toSet()

    @Test fun `the nipata u after a may before a vowel optionally becomes v (8_3_33)`() {
        assertEquals(setOf("किमु उक्तम्", "किम्वुक्तम्"),
            forms(pada("a", "किम्"), pada("b", "उ", Samjna.NIPATA), pada("c", "उक्तम्")))
        assertEquals(setOf("शमु अस्तु", "शम्वस्तु"),
            forms(pada("a", "शम्"), pada("b", "उ", Samjna.NIPATA), pada("c", "अस्तु")))
    }

    @Test fun `no v after a sound outside may`() {
        assertFalse(forms(pada("a", "तत्र"), pada("b", "उ", Samjna.NIPATA), pada("c", "अस्तु")).any { "त्रव" in it })
    }

    @Test fun `three ordinary padas join in one derivation`() {
        assertTrue("रामोऽत्रागच्छति" in forms(pada("a", "रामस्"), pada("b", "अत्र"), pada("c", "आगच्छति")))
    }
}
