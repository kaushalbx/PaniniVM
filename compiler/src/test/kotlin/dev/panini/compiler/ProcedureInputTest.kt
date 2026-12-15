package dev.panini.compiler

import dev.panini.execution.ExecutionResult
import dev.panini.execution.OutputKind
import dev.panini.execution.PaniniVM
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertTrue

/** Inputs with defaults, and procedures given to procedures. */
class ProcedureInputTest {
    private var next = 0
    private val show = { word: String -> "$word + अम् मुद्र् + णिच् + लोट् + सिप्" }
    private val is_ = "असँ + लट् + तिप् ।\n"
    private val call = "डुकृञ् + उ + लोट् + सिप् ।\n"

    private fun assertPrints(expected: List<String>, source: String) {
        val results = PaniniVM().evalScript(source)
        assertTrue(results.none { it !is ExecutionResult.Success }, "$results")
        assertEquals(expected, results.filterIsInstance<ExecutionResult.Success>()
            .filter { it.outputKind == OutputKind.CONSOLE }.map { it.value }, "interpreter")
        assertEquals(expected, PaniniRuntime.captureConsole<Any?> {
            BytecodeCompiler.compileAndLoad(source, "ProcedureInput${next++}").getMethod("execute").invoke(null) }.second, "compiler")
    }

    private val sum = "सङ्कलन + सुँ नाम प्रक्रिया + सुँ ${is_}वाम + सुँ नाम मान + सुँ सङ्ख्या + सुँ ${is_}" +
        "दक्षिण + सुँ नाम मान + सुँ सङ्ख्या + सुँ ${is_}दक्षिण + ङि अनुक्त + ङि दक्षिण + सुँ दशन् + जस् ${is_}" +
        "वाम + अम् दक्षिण + अम् च युज् + णिच् + लोट् + सिप् ततः मुद्र् + णिच् + लोट् + सिप् ॥\n"

    @Test fun `an input left unsaid takes its default`() {
        assertPrints(listOf("त्रीणि"), sum + "एक + अम् द्वि + औट् च सङ्कलन + टा $call")
        assertPrints(listOf("एकादश"), sum + "एक + अम् सङ्कलन + टा $call")
        assertPrints(listOf("एकादश"), sum + "वाम + ङि एक + अम् सङ्कलन + टा $call")
    }

    @Test fun `an input with no default is still needed`() {
        val failure = assertIs<ExecutionResult.Failure>(PaniniVM().evalScript(sum + "सङ्कलन + टा $call").last())
        assertEquals("PROCEDURE_ARITY_MISMATCH", failure.diagnostic?.code, failure.message)
    }

    @Test fun `a default for no input is refused`() {
        val failure = assertIs<ExecutionResult.Failure>(PaniniVM().evalScript(
            sum.replace("दक्षिण + ङि अनुक्त + ङि दक्षिण + सुँ", "मूल्य + ङि अनुक्त + ङि मूल्य + सुँ") + "एक + अम् द्वि + औट् च सङ्कलन + टा $call").last())
        assertEquals("DEFAULT_WITHOUT_PARAMETER", failure.diagnostic?.code, failure.message)
    }

    @Test fun `a procedure is given to another`() {
        val both = "प्रदर्शन + सुँ नाम प्रक्रिया + सुँ ${is_}अङ्क + सुँ नाम मान + सुँ सङ्ख्या + सुँ ${is_}${show("अङ्क")} ॥\n" +
            "द्विगुणन + सुँ नाम प्रक्रिया + सुँ ${is_}अङ्क + सुँ नाम मान + सुँ सङ्ख्या + सुँ ${is_}अङ्क + ङस् द्वि-गुण + अम् मुद्र् + णिच् + लोट् + सिप् ॥\n" +
            "प्रयोग + सुँ नाम प्रक्रिया + सुँ ${is_}विधि + सुँ नाम मान + सुँ शब्द + सुँ ${is_}पञ्चन् + शस् विधि + टा डुकृञ् + उ + लोट् + सिप् ॥\n"
        assertPrints(listOf("पञ्चन्"), both + "विधि + ङि प्रदर्शन + अम् प्रयोग + टा $call")
        assertPrints(listOf("दश"), both + "विधि + ङि द्विगुणन + अम् प्रयोग + टा $call")
    }

    @Test fun `a collection action takes the procedure an input names`() {
        val test = { name: String, order: String -> "$name + सुँ नाम प्रक्रिया + सुँ ${is_}वाम + सुँ नाम मान + सुँ सङ्ख्या + सुँ ${is_}दक्षिण + सुँ नाम मान + सुँ सङ्ख्या + सुँ ${is_}" +
            "यदि वाम + सुँ दक्षिण + ङसिँ $order + सुँ असँ + लट् + तिप् तर्हि फल + सुँ सत्य + सुँ असँ + लट् + तिप् अन्यथा फल + सुँ असत्य + सुँ असँ + लट् + तिप् ॥NL" }
        val source = { name: String -> (test("बृहत्तर", "अधिक") + test("लघुत्तर", "न्यून") +
            "विन्यास + सुँ नाम प्रक्रिया + सुँ ${is_}विधि + सुँ नाम मान + सुँ शब्द + सुँ ${is_}" +
            "दत्तसूची + अम् विधि + टा अनु + क्रमुँ + णिच् + लोट् + सिप् ततः मुद्र् + णिच् + लोट् + सिप् ॥NL" +
            "त्रि + जस् एक + सुँ द्वि + औ इति दत्तसूची + सुँ नाम सङ्ख्या + आम् सूची + सुँ ${is_}" +
            "विधि + ङि $name + अम् विन्यास + टा $call").replace("NL", "\n") }
        assertPrints(listOf("[त्रि, द्वि, एक]"), source("बृहत्तर"))
        assertPrints(listOf("[एक, द्वि, त्रि]"), source("लघुत्तर"))
    }
}
