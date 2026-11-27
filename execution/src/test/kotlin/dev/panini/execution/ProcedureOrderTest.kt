package dev.panini.execution

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertTrue

/** अनु + क्रमुँ + णिच् with a karaṇa orders a list by a procedure answering "does the first come before the second?". */
class ProcedureOrderTest {
    private val list = "पञ्चन् + जस् एक + सुँ चतुर् + जस् द्वि + औ इति दत्त + सुँ नाम सङ्ख्या + आम् सूची + सुँ असँ + लट् + तिप् ।\n"

    private fun precedes(name: String, body: String) = "$name + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
        "प्रथम + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n" +
        "द्वितीय + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n" + body

    private val larger = precedes("बृहत्तर",
        "यदि प्रथम + सुँ द्वितीय + ङसिँ अधिक + सुँ असँ + लट् + तिप् तर्हि फल + सुँ सत्य + सुँ असँ + लट् + तिप्\n" +
            "अन्यथा फल + सुँ असत्य + सुँ असँ + लट् + तिप् ॥\n")

    private fun shown(source: String): String {
        val results = PaniniVM().evalScript(source)
        assertTrue(results.none { it is ExecutionResult.Failure }, results.filterIsInstance<ExecutionResult.Failure>().toString())
        return assertIs<ExecutionResult.Success>(results.last()).value
    }

    @Test fun `orders by a procedure`() {
        assertEquals("[पञ्चन्, चतुर्, द्वि, एक]", shown(larger + list + "दत्त + अम् बृहत्तर + टा अनु + क्रमुँ + णिच् + लोट् + सिप् ।"))
    }

    @Test fun `members the procedure does not separate keep their order`() {
        val never = precedes("तुल्य", "फल + सुँ असत्य + सुँ असँ + लट् + तिप् ॥\n")
        assertEquals("[पञ्चन्, एक, चतुर्, द्वि]", shown(never + list + "दत्त + अम् तुल्य + टा अनु + क्रमुँ + णिच् + लोट् + सिप् ।"))
    }

    @Test fun `without a karana the natural order is kept`() {
        assertEquals("[एक, द्वि, चतुर्, पञ्चन्]", shown(list + "दत्त + अम् अनु + क्रमुँ + णिच् + लोट् + सिप् ।"))
    }

    @Test fun `a procedure that does not answer with a truth is an error`() {
        val numeric = precedes("योग", "प्रथम + अम् द्वितीय + अम् च युज् + णिच् + लोट् + सिप् ॥\n")
        val failure = PaniniVM().evalScript(numeric + list + "दत्त + अम् योग + टा अनु + क्रमुँ + णिच् + लोट् + सिप् ।")
            .filterIsInstance<ExecutionResult.Failure>().single()
        assertTrue("must produce a typed truth value" in failure.message, failure.message)
    }
}
