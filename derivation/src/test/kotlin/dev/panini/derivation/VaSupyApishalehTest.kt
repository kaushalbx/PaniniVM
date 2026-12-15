package dev.panini.derivation

import dev.panini.shiksha.Samjna
import kotlin.test.*

class VaSupyApishalehTest {
    private val engine = SandhiEngine()
    private fun forms(left: String, right: String, vararg env: DerivationalEnvironment) = engine.joinAll(listOf(
        SandhiEngine.Pada(DerivationTerm("p", left, TermKind.PRATIPADIKA, upadesha = left), samjnas = setOf(Samjna.UPASARGA)),
        SandhiEngine.Pada(DerivationTerm("v", right, TermKind.PRATIPADIKA, upadesha = right))),
        environments = env.toSet() + DerivationalEnvironment.KRIYAYOGA).withoutIndependentOptions().map(engine::render).toSet()

    @Test fun `vrddhi before a namadhatu is optional (6_1_92)`() {
        // 6.1.128 ऋत्यकः adds the hiatus form (प्र ऋषभीयति) beside these.
        assertTrue(forms("प्र", "ऋषभीयति", DerivationalEnvironment.NAMADHATU).containsAll(setOf("प्रार्षभीयति", "प्रर्षभीयति")))
        assertTrue(forms("उप", "ऋषभीयति", DerivationalEnvironment.NAMADHATU).containsAll(setOf("उपार्षभीयति", "उपर्षभीयति")))
    }

    @Test fun `a primary root still takes vrddhi only (6_1_91)`() {
        val forms = forms("प्र", "ऋच्छति")
        assertTrue("प्रार्च्छति" in forms && "प्रर्च्छति" !in forms, forms.toString())
    }
}
