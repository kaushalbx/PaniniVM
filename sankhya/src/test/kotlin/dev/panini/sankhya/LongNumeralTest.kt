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
        for ((value, word) in listOf(16430L to "त्रिंशदधिकचतुःशताधिकषट्सहस्राधिकायुत", 1666000L to "षट्सहस्राधिकषडयुताधिकषड्लक्षाधिकप्रयुत",
            10300066L to "षट्षष्ट्यधिकत्रिलक्षाधिककोटि", 16373L to "त्रयःसप्तत्यधिकत्रिशताधिकषट्सहस्राधिकायुत"))
            assertEquals(word, deriver.derive(value).final.surface)
    }

    /** 6.3.46–6.3.49 and the vārttika on 6.3.109 reach a unit before its ten anywhere in the numeral, not at its start alone. */
    @Test fun `a unit before its ten takes its own form inside a numeral`() {
        for ((millions, word) in listOf(11 to "एकाधिकैकादशकोटि", 12 to "एकाधिकद्वादशकोटि", 13 to "एकाधिकत्रयोदशकोटि", 16 to "एकाधिकषोडशकोटि",
            18 to "एकाधिकाष्टादशकोटि", 23 to "एकाधिकत्रयोविंशतिकोटि", 42 to "एकाधिकद्वाचत्वारिंशत्कोटि"))
            assertEquals(word, deriver.derive(millions * 10_000_000L + 1).final.surface)
        assertEquals("षोडशाधिकषोडशकोटि", deriver.derive(160000016L).final.surface)
        assertEquals("त्रयोदशाधिकत्रयोविंशतिकोटि", deriver.derive(230000013L).final.surface)
        // Two such units in one numeral do not disturb each other: each half is as it is beside एक or शत.
        val chosen = listOf(11L, 12L, 13L, 16L, 18L, 23L, 28L, 33L, 43L, 53L, 63L, 66L, 73L, 93L, 96L)
        val before = chosen.associateWith { deriver.derive(it + 100).final.surface.removeSuffix("शत") }
        val after = chosen.associateWith { deriver.derive(it * 10_000_000L + 1).final.surface.removePrefix("एकाधिक".dropLast(1)) }
        for (low in chosen) for (high in chosen)
            assertEquals(before.getValue(low).dropLast(1) + after.getValue(high), deriver.derive(high * 10_000_000L + low).final.surface, "$high, $low")
    }

    /** 8.3.15, 8.3.34, 8.3.36 and 8.3.41, whose list in the Kāśikā has चतुर् (चतुष्कपालम्). */
    @Test fun `the र् of चतुर् is visarga or its substitute anywhere in a numeral`() {
        for ((value, word) in listOf(34L to "चतुस्त्रिंशत्", 44L to "चतुश्चत्वारिंशत्", 54L to "चतुष्पञ्चाशत्", 64L to "चतुःषष्टि", 74L to "चतुःसप्तति",
            84L to "चतुरशीति", 94L to "चतुर्नवति", 400L to "चतुःशत", 40_000_000L to "चतुष्कोटि", 4_000_000L to "चतुष्प्रयुत",
            434L to "चतुस्त्रिंशदधिकचतुःशत", 454L to "चतुष्पञ्चाशदधिकचतुःशत", 4454L to "चतुष्पञ्चाशदधिकचतुःशताधिकचतुःसहस्र",
            40_000_054L to "चतुष्पञ्चाशदधिकचतुष्कोटि")) assertEquals(word, deriver.derive(value).final.surface)
        assertEquals("चतुष्पञ्चाशत्तम", SankhyaGenerator().ordinalVariants(54L).map { it.final.surface }.single { it.endsWith("तम") })
    }

    @Test fun `अ and ए join by वृद्धिरेचि in a numeral`() {
        assertEquals("त्र्यधिकैकाधिकशतकोटि", deriver.derive(1010000003L).final.surface)
    }

    @Test fun `a thousand nines have a word`() {
        val word = SankhyaCountingFormRenderer().render(BigInteger.TEN.pow(1000) - BigInteger.ONE)
        assertTrue(word.startsWith("नवनवत्यधिकनवशताधिक") && word.endsWith("कोटिः"), word.take(80))
    }
}
