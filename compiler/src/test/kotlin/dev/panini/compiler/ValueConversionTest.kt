package dev.panini.compiler

import dev.panini.execution.ExecutionResult
import dev.panini.execution.PaniniVM
import dev.panini.execution.SanskritValue
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/** A value read as another kind with क्यङ् (3.1.11, §4.2), in both backends. */
class ValueConversionTest {
    private val seven = "पद + सुँ सप्तन् + जस् भू + लोट् + तिप् ।\n"

    private fun compiled(source: String, name: String): SanskritValue {
        @Suppress("UNCHECKED_CAST")
        val values = BytecodeCompiler.compileAndLoad(source, name).getMethod("execute").invoke(null) as Map<String, SanskritValue>
        return values.getValue("LastResult")
    }

    @Test fun `a number acts as a word and the word acts as the number again`() {
        val asWord = seven + "पद + सुँ शब्द + क्यङ् + लोट् + त ।\n"
        val word = PaniniVM().evalScript(asWord).last() as ExecutionResult.Success
        assertTrue(word.typedValue is SanskritValue.Shabda, word.toString())
        assertTrue(compiled(asWord, "AsWord") is SanskritValue.Shabda)
        val back = asWord + "फल + सुँ सङ्ख्या + क्यङ् + लोट् + त ।\n"
        val number = PaniniVM().evalScript(back).last() as ExecutionResult.Success
        assertEquals(7L, (number.typedValue as SanskritValue.Sankhya).value)
        assertEquals(7L, (compiled(back, "AsNumber") as SanskritValue.Sankhya).value)
    }

    @Test fun `a word that is no number fails with NOT_A_NUMBER, which अन्यथा catches`() {
        val failure = PaniniVM().evalScript("राम + सुँ सङ्ख्या + क्यङ् + लोट् + त ।\n").last()
        assertTrue(failure is ExecutionResult.Failure && failure.diagnostic?.code == "NOT_A_NUMBER", failure.toString())
        val caught = PaniniVM().evalScript("राम + सुँ सङ्ख्या + क्यङ् + लोट् + त अन्यथा शून्य + अम् मुद्र् + णिच् + लोट् + सिप् ।\n").last()
        assertTrue(caught is ExecutionResult.Success, caught.toString())
    }

    @Test fun `a list acts as a group and the group as a list again, in both backends`() {
        val list = "त्रि + जस् अष्टन् + जस् एक + सुँ षष् + जस् इति सूची + सुँ असँ + लट् + तिप् ।\n"
        val asGroup = list + "सूची + सुँ गण + क्यङ् + लोट् + त ।\n"
        assertTrue((PaniniVM().evalScript(asGroup).last() as ExecutionResult.Success).typedValue is SanskritValue.Gana)
        assertTrue(compiled(asGroup, "AsGroup") is SanskritValue.Gana)
        val back = asGroup + "फल + सुँ सूची + क्यङ् + लोट् + त ।\n"
        assertEquals(4, ((PaniniVM().evalScript(back).last() as ExecutionResult.Success).typedValue as SanskritValue.Suchi).items.size)
        assertEquals(4, (compiled(back, "AsList") as SanskritValue.Suchi).items.size)
    }

    @Test fun `a range acts as a list of its numbers`() {
        val asList = "एक + ङसिँ चतुर् + शस् परि + अन्त + अम् इति सीमा + सुँ असँ + लट् + तिप् ।\nसीमा + सुँ सूची + क्यङ् + लोट् + त ।\n"
        assertEquals(4, ((PaniniVM().evalScript(asList).last() as ExecutionResult.Success).typedValue as SanskritValue.Suchi).items.size)
        assertEquals(4, (compiled(asList, "RangeAsList") as SanskritValue.Suchi).items.size)
        val asGroup = asList.replace("सूची + क्यङ्", "गण + क्यङ्")
        assertTrue(compiled(asGroup, "RangeAsGroup") is SanskritValue.Gana)
    }

    @Test fun `a single value cannot act as a list`() {
        val failure = PaniniVM().evalScript("पद + सुँ सप्तन् + जस् भू + लोट् + तिप् ।\nपद + सुँ सूची + क्यङ् + लोट् + त ।\n").last()
        assertTrue(failure is ExecutionResult.Failure && failure.diagnostic?.code == "NOT_A_COLLECTION", failure.toString())
    }
}
