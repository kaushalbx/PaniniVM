package dev.panini.compiler

import dev.panini.execution.ExecutionResult
import dev.panini.execution.PaniniVM
import dev.panini.execution.SanskritValue
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

/** द्वयोः त्रयाणां च योगं कुरु (2.3.65 कर्तृकर्मणोः कृति), and domains wherever they stand. */
class GenitiveProcedureCallTest {
    private val body = "प्रथम + टाप् + अम् सङ्ख्या + अम् च द्वितीय + टाप् + अम् सङ्ख्या + अम् च वि + युज् + णिच् + लोट् + सिप् ॥\n"
    private val difference = "योग + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n$body"
    private val make = "डुकृञ् + उ + लोट् + सिप्"
    private var programs = 0

    @Suppress("UNCHECKED_CAST")
    private fun both(source: String): String {
        val last = assertIs<ExecutionResult.Success>(PaniniVM().evalScript(source).last(), source)
        val value = last.typedValue ?: SanskritValue.of(last.value)
        val compiled = (BytecodeCompiler.compileAndLoad(source, "GenitiveCall${programs++}").getMethod("execute")
            .invoke(null) as Map<String, SanskritValue>).getValue("LastResult")
        assertEquals(value.toDisplayText(), compiled.toDisplayText(), source)
        return compiled.toDisplayText()
    }

    @Test fun `the objects of an action noun stand in the genitive and keep their order`() {
        val expected = both("${difference}सप्तन् + शस् त्रि + शस् च योग + टा $make ।")
        assertEquals("चत्वारि", expected)
        assertEquals(expected, both("${difference}सप्तन् + आम् त्रि + आम् च योग + अम् $make ।"))
        assertEquals(expected, both("$difference$make योग + अम् सप्तन् + आम् त्रि + आम् च ।"))
    }

    @Test fun `a stored value may be such an object`() {
        assertEquals("त्रीणि", both("${difference}पञ्चन् + शस् मान + ङि स्था + णिच् + लोट् + सिप् ।\n" +
            "मान + ङस् द्वि + ओस् च योग + अम् $make ।"))
    }

    @Test fun `a procedure's own inputs may be such objects`() {
        val outer = "परीक्षण + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
            "वाम + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n" +
            "वाम + ङस् एक + ङस् च योग + अम् $make ॥\n"
        assertEquals("अष्ट", both("$difference${outer}नवन् + शस् परीक्षण + टा $make ।"))
    }

    @Test fun `a domain is told from the objects wherever it stands`() {
        val declared = "गणित + ङस् $difference"
        for (call in listOf(
            "गणित + ङस् सप्तन् + शस् त्रि + शस् च योग + टा $make ।",
            "सप्तन् + शस् त्रि + शस् च गणित + ङस् योग + टा $make ।",
            "योग + टा सप्तन् + शस् त्रि + शस् च गणित + ङस् $make ।",
            "गणित + ङस् सप्तन् + आम् त्रि + आम् च योग + अम् $make ।",
            "सप्तन् + आम् त्रि + आम् च गणित + ङस् योग + अम् $make ।",
        )) assertEquals("चत्वारि", both(declared + call))
    }
}
