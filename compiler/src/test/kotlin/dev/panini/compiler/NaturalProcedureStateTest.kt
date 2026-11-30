package dev.panini.compiler

import dev.panini.execution.ExecutionResult
import dev.panini.execution.PaniniVM
import dev.panini.execution.SanskritValue
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertTrue

/** Names a program may choose, where a procedure's names live, and placing a prior action's result. */
class NaturalProcedureStateTest {
    @Suppress("UNCHECKED_CAST")
    private fun compiled(source: String, name: String) =
        BytecodeCompiler.compileAndLoad(source, name).getMethod("execute").invoke(null) as Map<String, SanskritValue>

    private fun check(source: String, name: String, expected: Long) {
        val results = PaniniVM().evalScript(source)
        val value = assertIs<ExecutionResult.Success>(results.last(), results.toString()).typedValue
        assertEquals(expected, assertIs<SanskritValue.Sankhya>(value, results.toString()).value)
        assertEquals(expected, assertIs<SanskritValue.Sankhya>(compiled(source, name).getValue("LastResult")).value)
    }

    @Test fun `operator words without an operand are ordinary names`() =
        listOf("मूल", "पद", "परिधि", "क्षेत्रफल", "वर्ग", "घन").forEachIndexed { index, word ->
            check("""
                चतुर् + शस् $word + ङि स्था + णिच् + लोट् + सिप् ।
                $word + अम् त्रि + शस् च युज् + णिच् + लोट् + सिप् ।
            """.trimIndent(), "OperatorName$index", 7)
        }

    @Test fun `a procedure without parameters creates names for its caller`() = check("""
        स्थापन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
        चतुर् + शस् अङ्क + ङि स्था + णिच् + लोट् + सिप् ॥
        स्थापन + टा डुकृञ् + उ + लोट् + सिप् ।
        अङ्क + अम् त्रि + शस् च युज् + णिच् + लोट् + सिप् ।
    """.trimIndent(), "CreatedName", 7)

    @Test fun `names created through nested calls without parameters reach the program`() = check("""
        स्थापन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
        चतुर् + शस् अङ्क + ङि स्था + णिच् + लोट् + सिप् ॥
        बाह्य + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
        स्थापन + टा डुकृञ् + उ + लोट् + सिप् ॥
        बाह्य + टा डुकृञ् + उ + लोट् + सिप् ।
        अङ्क + अम् त्रि + शस् च युज् + णिच् + लोट् + सिप् ।
    """.trimIndent(), "NestedCreatedName", 7)

    @Test fun `a name created under a call with parameters belongs to that call`() {
        val source = """
            स्थापन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            चतुर् + शस् अङ्क + ङि स्था + णिच् + लोट् + सिप् ॥
            बाह्य + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।
            स्थापन + टा डुकृञ् + उ + लोट् + सिप् ।
            अङ्क + अम् मान + अम् च युज् + णिच् + लोट् + सिप् ॥
            पञ्चन् + शस् बाह्य + टा डुकृञ् + उ + लोट् + सिप् ।
        """.trimIndent()
        check(source, "CallOwnedName", 9)
        val values = compiled(source, "CallOwnedNameGone")
        assertTrue("अङ्क" !in values, values.toString())
        val after = PaniniVM().evalScript(source + "\nअङ्क + अम् एक + अम् च युज् + णिच् + लोट् + सिप् ।")
        assertIs<ExecutionResult.Failure>(after.last(), after.toString())
    }

    @Test fun `a prior sum is what is placed`() = check("""
        चतुर् + शस् त्रि + शस् च युज् + णिच् + क्त्वा अङ्क + ङि स्था + णिच् + लोट् + सिप् ।
        अङ्क + अम् एक + अम् च युज् + णिच् + लोट् + सिप् ।
    """.trimIndent(), "PlacedSum", 8)

    @Test fun `a prior read is what is placed`() = check("""
        पञ्चन् + जस् एक + सुँ चतुर् + जस् इति दत्तसूची + सुँ नाम सङ्ख्या + आम् सूची + सुँ असँ + लट् + तिप् ।
        द्वि + औट् स्थान + ङि स्था + णिच् + लोट् + सिप् ।
        दत्तसूची + ङसिँ स्थान + ङि मूल्य + अम् ग्रहँ + क्त्वा अङ्क + ङि स्था + णिच् + लोट् + सिप् ।
        अङ्क + अम् एक + अम् च युज् + णिच् + लोट् + सिप् ।
    """.trimIndent(), "PlacedRead", 2)

    @Test fun `prior results with upasargas are placed`() = check("""
        नवन् + शस् द्वि + औट् च गुण + णिच् + क्त्वा अङ्क + ङि स्था + णिच् + लोट् + सिप् ।
        अङ्क + अम् एक + अम् च वि + युज् + णिच् + ल्यप् अङ्क + ङि स्था + णिच् + लोट् + सिप् ।
        अङ्क + अम् एक + अम् च युज् + णिच् + लोट् + सिप् ।
    """.trimIndent(), "PlacedDifference", 18)

    @Test fun `a prior choice is placed`() = check("""
        त्रि + ङसिँ त्रि + शस् परि + अन्त + अम् इति सीमा + सुँ असँ + लट् + तिप् ।
        चिञ् + क्त्वा अङ्क + ङि स्था + णिच् + लोट् + सिप् ।
        अङ्क + अम् एक + अम् च युज् + णिच् + लोट् + सिप् ।
    """.trimIndent(), "PlacedChoice", 4)

    @Test fun `an exclusion before a prior choice qualifies the choice`() = check("""
        एक + ङसिँ त्रि + शस् परि + अन्त + अम् इति सीमा + सुँ असँ + लट् + तिप् ।
        एक + सुँ द्वि + औ इति क्रम + सुँ नाम सङ्ख्या + आम् सूची + सुँ असँ + लट् + तिप् ।
        क्रम + अम् वृज् + णिच् + क्त्वा चिञ् + क्त्वा अङ्क + ङि स्था + णिच् + लोट् + सिप् ।
        अङ्क + अम् एक + अम् च युज् + णिच् + लोट् + सिप् ।
    """.trimIndent(), "ExcludedChoice", 4)

    @Test fun `an object written with the placing verb is kept`()= check("""
        चतुर् + शस् त्रि + शस् च युज् + णिच् + क्त्वा एक + अम् अङ्क + ङि स्था + णिच् + लोट् + सिप् ।
        अङ्क + अम् एक + अम् च युज् + णिच् + लोट् + सिप् ।
    """.trimIndent(), "PlacedWritten", 2)

    @Test fun `a numeral word cannot name a value`() {
        val source = "पञ्चन् + शस् शत + ङि स्था + णिच् + लोट् + सिप् ।"
        val failure = assertIs<ExecutionResult.Failure>(PaniniVM().evalScript(source).last())
        assertEquals("RESERVED_NUMERAL_NAME", failure.diagnostic?.code)
        val rejected = kotlin.test.assertFailsWith<CompilerUnsupportedException> { compiled(source, "NumeralName") }
        assertEquals("RESERVED_NUMERAL_NAME", rejected.diagnostic?.code)
    }
}
