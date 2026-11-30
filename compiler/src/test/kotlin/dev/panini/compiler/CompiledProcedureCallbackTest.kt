package dev.panini.compiler

import dev.panini.execution.ExecutionResult
import dev.panini.execution.PaniniVM
import dev.panini.execution.SanskritValue
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/** Compiled collection actions call a program's procedures back as the interpreter does. */
class CompiledProcedureCallbackTest {
    private val list = "पञ्चन् + जस् एक + सुँ चतुर् + जस् द्वि + औ इति दत्त + सुँ नाम सङ्ख्या + आम् सूची + सुँ असँ + लट् + तिप् ।\n"

    private fun agree(source: String, name: String): SanskritValue {
        val results = PaniniVM().evalScript(source)
        assertTrue(results.none { it is ExecutionResult.Failure }, results.toString())
        val interpreted = (results.last() as ExecutionResult.Success).typedValue
        @Suppress("UNCHECKED_CAST")
        val compiled = (BytecodeCompiler.compileAndLoad(source, name).getMethod("execute").invoke(null)
            as Map<String, SanskritValue>).getValue("LastResult")
        assertEquals(interpreted, compiled)
        return compiled
    }

    @Test fun `filter by a procedure reading its caller's bound`() {
        val source = "लघु + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
            "सदस्य + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n" +
            "यदि सदस्य + सुँ सीमा + ङसिँ न्यून + सुँ असँ + लट् + तिप् तर्हि फल + सुँ सत्य + सुँ असँ + लट् + तिप्\n" +
            "अन्यथा फल + सुँ असत्य + सुँ असँ + लट् + तिप् ॥\n" + list +
            "त्रि + शस् सीमा + ङि स्था + णिच् + लोट् + सिप् ।\n" +
            "दत्त + अम् लघु + टा वि + वृजीँ + लोट् + थास् ।"
        assertEquals("[एक, द्वि]", agree(source, "CompiledCallbackFilter").toDisplayText())
    }

    @Test fun `map by a procedure`() {
        val source = "द्विगुण + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
            "सदस्य + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n" +
            "सदस्य + अम् सदस्य + अम् च युज् + णिच् + लोट् + सिप् ॥\n" + list +
            "दत्त + अम् द्विगुण + टा सम् + यु + लोट् + सिप् ।"
        assertEquals(listOf(10L, 2L, 8L, 4L),
            (agree(source, "CompiledCallbackMap") as SanskritValue.Suchi).items.map { (it as SanskritValue.Sankhya).value })
    }

    @Test fun `fold by a two-parameter procedure, accumulator first`() {
        fun fold(name: String, body: String) = "$name + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
            "सञ्चित + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n" +
            "सदस्य + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n" + body + list +
            "दत्त + अम् $name + टा शून्य + ङे सम् + क्षिपँ + लोट् + सिप् ।"
        assertEquals("द्वादश", agree(fold("योग", "सञ्चित + अम् सदस्य + अम् च युज् + णिच् + लोट् + सिप् ॥\n"),
            "CompiledCallbackFoldSum").toDisplayText())
        assertEquals("द्वि", agree(fold("नवीन", "फल + सुँ सदस्य + सुँ असँ + लट् + तिप् ॥\n"),
            "CompiledCallbackFoldOrder").toDisplayText())
    }

    @Test fun `order by a procedure`() {
        val source = "बृहत्तर + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
            "प्रथम + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n" +
            "द्वितीय + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n" +
            "यदि प्रथम + सुँ द्वितीय + ङसिँ अधिक + सुँ असँ + लट् + तिप् तर्हि फल + सुँ सत्य + सुँ असँ + लट् + तिप्\n" +
            "अन्यथा फल + सुँ असत्य + सुँ असँ + लट् + तिप् ॥\n" + list +
            "दत्त + अम् बृहत्तर + टा अनु + क्रमुँ + णिच् + लोट् + सिप् ।"
        assertEquals("[पञ्चन्, चतुर्, द्वि, एक]", agree(source, "CompiledCallbackOrder").toDisplayText())
        // बृहत्तरेण प्रतिक्रमय: the reverse of the order the procedure gives.
        val reverse = source.replace("बृहत्तर + टा अनु + क्रमुँ", "बृहत्तर + टा प्रति + क्रमुँ")
        assertEquals("[एक, द्वि, चतुर्, पञ्चन्]", agree(reverse, "CompiledCallbackOrderReverse").toDisplayText())
    }

    @Test fun `the ordering example prints the ordered list, then its sum`() {
        val source = java.io.File("examples/collections/order_by_procedure.pvm").readText(Charsets.UTF_8)
        val printed = PaniniVM().evalScript(source).filterIsInstance<ExecutionResult.Success>()
            .filter { it.outputKind == dev.panini.execution.OutputKind.CONSOLE }.map { it.value }
        assertEquals(listOf("[पञ्चन्, चतुर्, द्वि, एक]", "द्वादश"), printed)
        assertEquals("द्वादश", agree(source, "CompiledOrderExample").toDisplayText())
    }
}
