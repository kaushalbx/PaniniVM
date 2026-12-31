package dev.panini.compiler

import dev.panini.execution.ExecutionResult
import dev.panini.execution.PaniniVM
import dev.panini.execution.SanskritValue
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertIs

/** पूरण (5.2.48 तस्य पूरणे डट्) and सीमा as declared parameter and result types. */
class OrdinalAndRangeTypeTest {
    private val list = "दशन् + जस् विंशति + सुँ त्रिंशत् + सुँ इति दत्तसूची + सुँ नाम सङ्ख्या + आम् सूची + सुँ असँ + लट् + तिप् ।\n"
    private val takesPlace = list + """
        चयन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
        क्रमाङ्क + सुँ नाम मान + सुँ पूरण + सुँ असँ + लट् + तिप् ।
        दत्तसूची + ङसिँ क्रमाङ्क + ङि मूल्य + अम् ग्रहँ + श्ना + लोट् + सिप् ॥
    """.trimIndent() + "\n"

    @Suppress("UNCHECKED_CAST")
    private fun compiled(source: String, name: String) =
        BytecodeCompiler.compileAndLoad(source, name).getMethod("execute").invoke(null) as Map<String, SanskritValue>

    @Test fun `an ordinal parameter takes an ordinal`() {
        val source = takesPlace + "द्वि + तीय + अम् चयन + टा डुकृञ् + उ + लोट् + सिप् ।"
        val result = PaniniVM().evalScript(source).last()
        assertEquals(20L, assertIs<SanskritValue.Sankhya>(assertIs<ExecutionResult.Success>(result, result.toString()).typedValue).value)
        assertEquals(20L, assertIs<SanskritValue.Sankhya>(compiled(source, "OrdinalParameter").getValue("LastResult")).value)
    }

    @Test fun `an ordinal parameter refuses a cardinal`() {
        val source = takesPlace + "द्वि + औट् चयन + टा डुकृञ् + उ + लोट् + सिप् ।"
        assertIs<ExecutionResult.Failure>(PaniniVM().evalScript(source).last())
        assertFailsWith<Exception> { compiled(source, "OrdinalRefusesCardinal") }
    }

    private val range = "एक + ङसिँ पञ्चन् + शस् परि + अन्त + अम् इति सीमा + सुँ असँ + लट् + तिप् ।\n"
    private val returnsRange = """
        प्रत्यर्पण + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
        अवधि + सुँ नाम मान + सुँ सीमा + सुँ असँ + लट् + तिप् ।
        परिणाम + सुँ सीमा + सुँ असँ + लट् + तिप् ।
        फल + सुँ अवधि + सुँ असँ + लट् + तिप् ॥
    """.trimIndent() + "\n"

    @Test fun `a range parameter and result take a range`() {
        val result = PaniniVM().evalScript(range + returnsRange + "सीमा + अम् प्रत्यर्पण + टा डुकृञ् + उ + लोट् + सिप् ।").last()
        assertIs<SanskritValue.Range>(assertIs<ExecutionResult.Success>(result, result.toString()).typedValue)
    }

    private val declaresRange = """
        प्रत्यर्पण + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
        परिणाम + सुँ सीमा + सुँ असँ + लट् + तिप् ।
        एक + ङसिँ पञ्चन् + शस् परि + अन्त + अम् इति सीमा + सुँ असँ + लट् + तिप् ।
        फल + सुँ सीमा + सुँ असँ + लट् + तिप् ॥
        प्रत्यर्पण + टा डुकृञ् + उ + लोट् + सिप् ।
    """.trimIndent()

    @Test fun `a range declared in a procedure body is that call's range`() {
        val result = PaniniVM().evalScript(declaresRange).last()
        val range = assertIs<SanskritValue.Range>(assertIs<ExecutionResult.Success>(result, result.toString()).typedValue)
        assertEquals(1L to 5L, range.minimum.value to range.maximum.value)
        val compiledRange = assertIs<SanskritValue.Range>(compiled(declaresRange, "BodyRange").getValue("LastResult"))
        assertEquals(1L to 5L, compiledRange.minimum.value to compiledRange.maximum.value)
    }

    @Test fun `a range declared in a body does not leak to the caller`() {
        val printed = PaniniVM().evalScript(declaresRange + "\nसीमा + अम् मुद्र + णिच् + लोट् + सिप् ।").last()
        val value = assertIs<ExecutionResult.Success>(printed, printed.toString()).typedValue
        kotlin.test.assertFalse(value is SanskritValue.Range, value.toString())
        val compiledValue = compiled(declaresRange + "\nसीमा + अम् मुद्र + णिच् + लोट् + सिप् ।", "BodyRangeLocal")["LastResult"]
        kotlin.test.assertFalse(compiledValue is SanskritValue.Range, compiledValue.toString())
    }

    @Test fun `a range parameter refuses a number`() =
        assertIs<ExecutionResult.Failure>(PaniniVM().evalScript(range + returnsRange +
            "पञ्चन् + शस् प्रत्यर्पण + टा डुकृञ् + उ + लोट् + सिप् ।").last()).let { }
}
