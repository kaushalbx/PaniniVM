package dev.panini.sankhya

import java.math.BigInteger
import kotlin.random.Random
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class LongNumeralTest {
    private val builder = SankhyaExpressionBuilder()
    private val deriver = CardinalSankhyaDeriver()

    /** The word put together from pieces is the word one derivation gives. */
    @Test fun `a long numeral is derived the same in pieces`() {
        val random = Random(7)
        val chosen = listOf("10000000000000000000", "100000000000000000001", "1010000003", "30000040000005000000600000", "99999999999999999999")
        // Sparse digits bring every numeral next to अधिक.
        val sparse = List(60) { (1..22).joinToString("", prefix = "1") { if (random.nextInt(3) == 0) random.nextInt(10).toString() else "0" } }
        for (digits in chosen + sparse + "10000300093") {
            val expression = builder.build(BigInteger(digits))
            assertEquals(deriver.derive(expression).final.surface, deriver.surface(expression), digits)
        }
    }

    /** 8.2.39 and 6.1.101 reach every place in the compound, not the first alone. */
    @Test fun `a rule applies at each of its places`() {
        for ((value, word) in listOf(16430L to "त्रिंशदधिकचतुर्शताधिकषट्सहस्राधिकायुत", 1666000L to "षट्सहस्राधिकषडयुताधिकषड्लक्षाधिकप्रयुत",
            10300066L to "षट्षष्ट्यधिकत्रिलक्षाधिककोटि", 16373L to "त्रयःसप्तत्यधिकत्रिशताधिकषट्सहस्राधिकायुत"))
            assertEquals(word, deriver.derive(value).final.surface)
    }

    @Test fun `अ and ए join by वृद्धिरेचि in a numeral`() {
        assertEquals("त्र्यधिकैकाधिकशतकोटि", deriver.derive(1010000003L).final.surface)
    }

    @Test fun `a thousand nines have a word`() {
        val word = SankhyaCountingFormRenderer().render(BigInteger.TEN.pow(1000) - BigInteger.ONE)
        assertTrue(word.startsWith("नवनवत्यधिकनवशताधिक") && word.endsWith("कोटिः"), word.take(80))
    }
}
