package dev.panini.sankhya

import kotlin.test.Test
import kotlin.test.assertEquals

class SankhyaEvaluatorTest {
    @Test
    fun `incomplete comparison numeral constructions report missing operands`() {
        for (marker in listOf("अधिक", "ऊन", "न्यून")) {
            for (stems in listOf(listOf(marker), listOf(marker, "शत"), listOf("एक", marker))) {
                val failure = kotlin.test.assertFailsWith<IllegalArgumentException> {
                    evaluator.evaluateStems(stems)
                }
                kotlin.test.assertTrue(marker in failure.message.orEmpty(), failure.message)
            }
        }
        kotlin.test.assertFailsWith<IllegalArgumentException> {
            evaluator.evaluateStems(listOf("अभि", "अधिक", "शत"))
        }
    }

    @Test
    fun `comparison numeral operands must respect the base magnitude`() {
        for (marker in listOf("अधिक", "ऊन", "न्यून")) {
            for (operand in listOf("शून्य", "शत", "सहस्र")) {
                kotlin.test.assertFailsWith<IllegalArgumentException> {
                    evaluator.evaluateStems(listOf(operand, marker, "शत"))
                }
            }
        }
    }

    private val evaluator = SankhyaEvaluator()

    @Test
    fun `evaluates primitives`() {
        assertEquals(1L, evaluator.evaluateStems(listOf("एक")).value)
        assertEquals(2L, evaluator.evaluateStems(listOf("द्वि")).value)
        assertEquals(6L, evaluator.evaluateStems(listOf("षष्")).value)
        assertEquals(10L, evaluator.evaluateStems(listOf("दशन्")).value)
        assertEquals(20L, evaluator.evaluateStems(listOf("विंशति")).value)
        assertEquals(100L, evaluator.evaluateStems(listOf("शत")).value)
    }

    @Test
    fun `evaluates additive unit plus ten`() {
        assertEquals(13L, evaluator.evaluateStems(listOf("त्रि", "दशन्")).value)
        assertEquals(22L, evaluator.evaluateStems(listOf("द्वि", "विंशति")).value)
        assertEquals(25L, evaluator.evaluateStems(listOf("पञ्चन्", "विंशति")).value)
    }

    @Test
    fun `evaluates multiplicative coefficient times magnitude`() {
        assertEquals(200L, evaluator.evaluateStems(listOf("द्वि", "शत")).value)
        assertEquals(5000L, evaluator.evaluateStems(listOf("पञ्चन्", "सहस्र")).value)
    }

    @Test
    fun `evaluates adhika expressions`() {
        assertEquals(101L, evaluator.evaluateStems(listOf("एक", "अधिक", "शत")).value)
        assertEquals(122L, evaluator.evaluateStems(listOf("द्वि", "विंशति", "अधिक", "शत")).value)
    }

    @Test
    fun `evaluates una expressions`() {
        assertEquals(19L, evaluator.evaluateStems(listOf("एक", "ऊन", "विंशति")).value)
        assertEquals(98L, evaluator.evaluateStems(listOf("द्वि", "न्यून", "शत")).value)
    }
}
