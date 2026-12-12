package dev.panini.compiler

import dev.panini.execution.ExecutionResult
import dev.panini.execution.PaniniVM
import dev.panini.execution.SanskritValue
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertIs
import kotlin.test.assertTrue

/** यद् … तद् selection (2.3.41 यतश्च निर्धारणम्), the same in the interpreter and the compiler. */
class RelativeClauseTest {
    private val list = "एक + सुँ सप्तन् + जस् नवन् + जस् इति सूची + सुँ असँ + लट् + तिप् ।\n"
    private val many = "यद् + जस् पञ्चन् + भ्यस् अधिक + जस् असँ + लट् + झि"
    private val keep = "महासूची + ङि स्था + णिच् + लोट् + सिप् ।\nमहासूची + अम् मुद्र् + णिच् + लोट् + सिप् ।"
    private var programs = 0

    private fun interpreted(source: String): List<ExecutionResult> = PaniniVM().evalScript(source)

    @Suppress("UNCHECKED_CAST")
    private fun compiled(source: String): Map<String, SanskritValue> =
        BytecodeCompiler.compileAndLoad(source, "RelativeClause${programs++}").getMethod("execute").invoke(null)
            as Map<String, SanskritValue>

    private fun both(source: String): String {
        val last = assertIs<ExecutionResult.Success>(interpreted(source).last())
        val text = compiled(source).getValue("LastResult").toDisplayText()
        assertEquals(last.value, text, source)
        return text
    }

    private fun bothFail(source: String, message: String) {
        val failure = assertIs<ExecutionResult.Failure>(interpreted(source).last())
        assertTrue(message in failure.message, failure.message)
        val error = assertFailsWith<Throwable> { compiled(source) }
        assertTrue(generateSequence(error) { it.cause }.any { message in it.message.orEmpty() }, error.toString())
    }

    @Test
    fun `a plural selects the list of members the clause holds for`() {
        assertEquals("[सप्तन्, नवन्]", both("${list}सूची + ङि $many तद् + शस् $keep"))
        // The whole may be genitive, and may follow यद्.
        assertEquals("[सप्तन्, नवन्]", both("${list}यद् + जस् सूची + ङस् पञ्चन् + भ्यस् अधिक + जस् असँ + लट् + झि तद् + शस् $keep"))
        val none = "यद् + जस् दशन् + भ्यस् अधिक + जस् असँ + लट् + झि"
        assertEquals("[]", both("${list}सूची + ङि $none तद् + शस् $keep"))
    }

    @Test
    fun `a singular selects exactly one member`() {
        val one = "सूची + ङि यद् + सुँ पञ्चन् + भ्यस् न्यून + सुँ असँ + लट् + तिप्"
        assertEquals("अष्ट", both("${list}सूची + ङि यद् + सुँ सप्तन् + भिस् सम + सुँ असँ + लट् + तिप् " +
            "तद् + अम् एक + अम् च युज् + णिच् + लोट् + सिप् ।"))
        assertIs<ExecutionResult.Success>(interpreted("$list$one तद् + अम् मुद्र् + णिच् + लोट् + सिप् ।").last())
        val several = "सूची + ङि यद् + सुँ पञ्चन् + भ्यस् अधिक + सुँ असँ + लट् + तिप् तद् + अम् मुद्र् + णिच् + लोट् + सिप् ।"
        bothFail(list + several, "exactly one member, but 2")
    }

    @Test
    fun `a relative clause works on a procedure parameter`() {
        val source = "${list}चयन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
            "सीमा + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n" +
            "सूची + ङि यद् + जस् सीमा + ङसिँ अधिक + जस् असँ + लट् + झि तद् + शस् मुद्र् + णिच् + लोट् + सिप् ॥\n" +
            "सप्तन् + शस् चयन + टा डुकृञ् + उ + लोट् + सिप् ।"
        assertEquals("[नवन्]", both(source))
    }

    @Test
    fun `the pronoun agrees with यद् and must be written`() {
        bothFail("${list}सूची + ङि $many तद् + अम् मुद्र् + णिच् + लोट् + सिप् ।", "agrees with its यद्")
        bothFail("${list}सूची + ङि $many एक + अम् मुद्र् + णिच् + लोट् + सिप् ।", "needs तद्")
        bothFail("${list}सूची + ङि यद् + जस् पञ्चन् + भ्यस् अधिक + जस् असँ + लट् + तिप् तद् + शस् मुद्र् + णिच् + लोट् + सिप् ।",
            "agrees with यद् in number")
        bothFail("${list}सूची + अम् $many तद् + शस् मुद्र् + णिच् + लोट् + सिप् ।", "2.3.41")
    }

    @Test
    fun `only a collection can be selected from`() {
        val source = "पञ्चन् + शस् अङ्क + ङि स्था + णिच् + लोट् + सिप् ।\nअङ्क + ङि $many तद् + शस् मुद्र् + णिच् + लोट् + सिप् ।"
        val failure = assertIs<ExecutionResult.Failure>(interpreted(source).last())
        assertTrue("list, group or kośa" in failure.message)
        // The compiler knows the kind of a stored number, so it refuses the program before it runs.
        assertFailsWith<Throwable> { compiled(source) }
    }

    @Test
    fun `तद् reaches past an unrelated sentence in both backends`() {
        assertEquals("षट्", both("पञ्चन् + शस् सङ्ख्या + ङि स्था + णिच् + लोट् + सिप् ।\n" +
            "एक + अम् मुद्र् + णिच् + लोट् + सिप् ।\n" +
            "तद् + अम् एक + अम् च युज् + णिच् + लोट् + सिप् ।"))
    }

    @Test
    fun `a dual selects exactly two members`() {
        val dual = "सूची + ङि यद् + औ पञ्चन् + भ्यस् %s + औ असँ + लट् + तस् तद् + औट् मुद्र् + णिच् + लोट् + सिप् ।"
        assertEquals("[सप्तन्, नवन्]", both(list + dual.format("अधिक")))
        bothFail(list + dual.format("न्यून"), "exactly two members, but 1")
    }

    @Test
    fun `tests joined by च must all hold`() {
        assertEquals("[सप्तन्]", both("${list}सूची + ङि यद् + जस् एक + ङसिँ अधिक + जस् असँ + लट् + झि च " +
            "अष्टन् + भ्यस् न्यून + जस् असँ + लट् + झि तद् + शस् $keep"))
    }

    @Test
    fun `a relative clause may be one branch of a condition`() {
        fun source(number: String) = "${list}यदि एक + सुँ $number सम + सुँ असँ + लट् + तिप् तर्हि सूची + ङि $many तद् + शस् " +
            "मुद्र् + णिच् + लोट् + सिप् अन्यथा एक + अम् मुद्र् + णिच् + लोट् + सिप् ।"
        assertEquals("[सप्तन्, नवन्]", both(source("एक + टा")))
        assertEquals("एक", both(source("द्वि + भ्याम्")))
    }
}
