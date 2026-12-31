package dev.panini.compiler

import dev.panini.execution.ExecutionResult
import dev.panini.execution.PaniniVM
import dev.panini.execution.SanskritValue
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

/** Ordinal member selection with any member noun that agrees, and with उद् + हृ. */
class MemberSelectorTest {
    private val list = "दशन् + जस् विंशति + सुँ त्रिंशत् + सुँ इति दत्त + सुँ नाम सङ्ख्या + आम् सूची + सुँ असँ + लट् + तिप् ।\n"

    @Suppress("UNCHECKED_CAST")
    private fun compiled(source: String, name: String) =
        BytecodeCompiler.compileAndLoad(source, name).getMethod("execute").invoke(null) as Map<String, SanskritValue>

    private fun check(selection: String, name: String, expected: Long) {
        val source = list + selection
        val result = PaniniVM().evalScript(source).last()
        assertEquals(expected, assertIs<SanskritValue.Sankhya>(assertIs<ExecutionResult.Success>(result, result.toString()).typedValue).value)
        assertEquals(expected, assertIs<SanskritValue.Sankhya>(compiled(source, name).getValue("LastResult")).value)
    }

    @Test fun `a member noun takes an agreeing ordinal`() {
        check("दत्त + ङस् द्वि + तीय + अम् सदस्य + अम् ग्रहँ + श्ना + लोट् + सिप् ।", "MemberNoun", 20)
        check("दत्त + ङस् द्वि + तीय + टाप् + अम् सङ्ख्या + अम् ग्रहँ + श्ना + लोट् + सिप् ।", "FeminineMember", 20)
        check("दत्त + ङस् त्रि + तीय + अम् मूल्य + अम् ग्रहँ + श्ना + लोट् + सिप् ।", "ValueNoun", 30)
    }

    @Test fun `a feminine member needs a feminine ordinal`() {
        val failure = assertIs<ExecutionResult.Failure>(PaniniVM().evalScript(list +
            "दत्त + ङस् द्वि + तीय + अम् सङ्ख्या + अम् ग्रहँ + श्ना + लोट् + सिप् ।").last())
        assertEquals("ORDINAL_OBJECT_GENDER_AGREEMENT", failure.diagnostic?.code)
    }

    @Test fun `an ordinal selects with ud-hr as antima does`() {
        check("दत्त + ङस् प्रथम + अम् उद् + हृ + लोट् + सिप् ।", "FirstExtracted", 10)
        check("दत्त + ङस् द्वि + तीय + अम् उद् + हृ + लोट् + सिप् ।", "SecondExtracted", 20)
    }
}
