package dev.panini.derivation

import kotlin.test.*

class PrshtaPrativacanaTest {
    private val engine = SandhiEngine()
    private fun forms(vararg env: DerivationalEnvironment) = engine.joinAll(
        listOf("अकार्षम्", "हि").mapIndexed { i, w -> SandhiEngine.Pada(DerivationTerm("w$i", w, TermKind.PRATIPADIKA)) }, environments = env.toSet())
        .withoutIndependentOptions().map(engine::render).toSet()

    @Test fun `in answering a question hi is optionally pluta (8_2_93)`() {
        forms(DerivationalEnvironment.PRSHTA_PRATIVACANA).let {
            assertTrue(it.any { f -> f.endsWith("हि३") }, it.toString())
            assertTrue(it.any { f -> f.endsWith("हि") }, it.toString())
        }
        assertTrue(forms().none { "३" in it })
    }
}
