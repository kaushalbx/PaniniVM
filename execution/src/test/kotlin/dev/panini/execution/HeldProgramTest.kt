package dev.panini.execution

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFalse
import kotlin.test.assertTrue

class HeldProgramTest {
    private fun number(value: Long) = SanskritValue.Sankhya(value, renderSankhyaResult(value) ?: "$value")
    private val held = HeldProgram()
    private val values = mapOf("अङ्क" to number(12), "सूची" to SanskritValue.Suchi(listOf(number(1))), "फल" to number(3))
    private fun more(than: String) = "अङ्क + सुँ $than + भ्यस् अधिक + सुँ असँ + लट् + तिप्"

    @Test fun `a condition is judged with the values given`() {
        assertEquals(true, held.holds(more("दशन्"), values).getOrThrow())
        assertEquals(false, held.holds(more("विंशति").replace("भ्यस्", "ङसिँ"), values).getOrThrow())
        assertEquals(true, held.holds("यदि ${more("दशन्")} ।", values).getOrThrow())
        assertEquals(false, held.holds("${more("दशन्")} च ${more("विंशति").replace("भ्यस्", "ङसिँ")}", values).getOrThrow())
        assertTrue(held.holds("अङ्क + अम्", values).isFailure)
        assertTrue(held.holds("", values).isFailure)
    }

    @Test fun `a value is a name, a number, digits or a sentence that works one out`() {
        fun valueOf(text: String) = (held.value(text, values).getOrThrow() as SanskritValue.Sankhya).value
        assertEquals(12, valueOf("अङ्क"))
        assertEquals(12, valueOf("अङ्क + अम्"))
        assertEquals(3, valueOf("फल"))
        assertEquals(7, valueOf("सप्तन्"))
        assertEquals(20, valueOf("विंशति"))
        assertEquals(45, valueOf("४५"))
        assertEquals(13, valueOf("अङ्क + अम् एक + अम् च युज् + णिच् + लोट् + सिप्"))
        assertEquals("राम", (held.value("राम", values).getOrThrow() as SanskritValue.Shabda).text)
    }

    @Test fun `a sentence that needs more than what the program knows is refused`() {
        assertTrue(held.value("निवेश + अम् सङ्ख्या + टा ग्रहँ + श्ना + लोट् + सिप्", values).isFailure)
    }

    @Test fun `a held program goes on with a value that was changed`() {
        val source = "पञ्चन् + शस् अङ्क + ङि स्था + णिच् + लोट् + सिप् ।\nअङ्क + अम् एक + अम् च युज् + णिच् + लोट् + सिप् ।"
        val vm = PaniniVM()
        val observer = object : ExecutionObserver {
            override fun beforeSentence(stop: SentenceStop) {
                if ("अङ्क" !in stop.values) return
                assertFalse(stop.change("फल", number(1)))
                assertFalse(stop.change("अज्ञात", number(1)))
                assertTrue(stop.change("अङ्क", number(9)))
                assertEquals(number(9), stop.values["अङ्क"])
            }
        }
        val results = vm.evalScript(source, sessionKey = "c", scope = vm.defaultScope.copy(observer = observer))
        assertEquals(10, ((results.last() as ExecutionResult.Success).typedValue as SanskritValue.Sankhya).value)
    }

    @Test fun `a loop tells of each judging of its condition`() {
        val source = "पञ्चन् + शस् अङ्क + ङि स्था + णिच् + लोट् + सिप् ।\nयावत् अङ्क + सुँ सप्तन् + भ्यस् न्यून + सुँ असँ + लट् + तिप् तावत् अथ\n" +
            "    अङ्क + अम् एक + टा वृधुँ + णिच् + लोट् + सिप् ।\nइति ।\nयदि अङ्क + सुँ सप्तन् + भिस् सम + सुँ असँ + लट् + तिप् तर्हि अङ्क + अम् मुद्र् + णिच् + लोट् + सिप् ।"
        val seen = mutableListOf<String>()
        val vm = PaniniVM()
        vm.evalScript(source, sessionKey = "l", scope = vm.defaultScope.copy(observer = object : ExecutionObserver {
            override fun beforeCondition(stop: SentenceStop) { seen += "again ${(stop.values["अङ्क"] as SanskritValue.Sankhya).value}" }
            override fun conditionJudged(condition: JudgedCondition) { seen += "${condition.held}" }
        }))
        assertEquals(listOf("true", "again 6", "true", "again 7", "false", "true"), seen)
    }
}
