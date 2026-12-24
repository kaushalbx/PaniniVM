package dev.panini.sankhya

import kotlin.test.Test
import kotlin.test.assertEquals

/** A numeral put together from pieces that share an अधिक is the numeral derived whole. */
class NumeralPiecesTest {
    @Test
    fun `pieces give the word the whole derivation gives`() {
        val deriver = CardinalSankhyaDeriver()
        val builder = SankhyaExpressionBuilder()
        val random = java.util.Random(7)
        val numbers = (0L..1200L) + (1200L..100_000L step 797) + (1..150).map { random.nextLong() ushr (1 + it % 50) } + Long.MAX_VALUE
        val differing = numbers.parallelStream().filter { deriver.derive(it).final.surface != deriver.surface(builder.build(it)) }.toList()
        assertEquals(emptyList(), differing)
    }
}
