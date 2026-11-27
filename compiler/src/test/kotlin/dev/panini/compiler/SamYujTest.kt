package dev.panini.compiler

import dev.panini.execution.ExecutionResult
import dev.panini.execution.PaniniVM
import dev.panini.execution.SanskritValue
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs

/** सम् + युज् + णिच्, "join together": numbers are added and lists joined; the values decide, in both backends. */
class SamYujTest {
    private val list = "एक + सुँ द्वि + औ इति दत्त + सुँ नाम सङ्ख्या + आम् सूची + सुँ असँ + लट् + तिप् ।\n"

    @Suppress("UNCHECKED_CAST")
    private fun compiled(source: String, name: String) =
        BytecodeCompiler.compileAndLoad(source, name).getMethod("execute").invoke(null) as Map<String, SanskritValue>

    private fun last(source: String): SanskritValue {
        val results = PaniniVM().evalScript(source)
        return assertIs<ExecutionResult.Success>(results.last(), results.toString()).typedValue!!
    }

    @Test fun `numbers are added`() {
        val source = "द्वि + औट् त्रि + शस् च सम् + युज् + णिच् + लोट् + सिप् ।"
        assertEquals(5L, assertIs<SanskritValue.Sankhya>(last(source)).value)
        assertEquals(5L, assertIs<SanskritValue.Sankhya>(compiled(source, "SamYujNumbers").getValue("LastResult")).value)
    }

    @Test fun `named numbers are added`() {
        val source = "द्वि + औट् राशि + ङि स्था + णिच् + लोट् + सिप् ।\nत्रि + शस् भाग + ङि स्था + णिच् + लोट् + सिप् ।\n" +
            "राशि + अम् भाग + अम् च सम् + युज् + णिच् + लोट् + सिप् ।"
        assertEquals(5L, assertIs<SanskritValue.Sankhya>(last(source)).value)
        assertEquals(5L, assertIs<SanskritValue.Sankhya>(compiled(source, "SamYujNamedNumbers").getValue("LastResult")).value)
    }

    @Test fun `lists are joined`() {
        val source = list + "दत्त + अम् दत्त + अम् च सम् + युज् + णिच् + लोट् + सिप् ।"
        fun members(value: SanskritValue) = (value as? SanskritValue.Suchi)?.items ?: assertIs<SanskritValue.Gana>(value).elements
        assertEquals(4, members(last(source)).size)
        assertEquals(4, members(compiled(source, "SamYujLists").getValue("LastResult")).size)
    }

    @Test fun `a prior joining is placed`() {
        val source = "द्वि + औट् त्रि + शस् च सम् + युज् + णिच् + क्त्वा राशि + ङि स्था + णिच् + लोट् + सिप् ।\n" +
            "राशि + अम् एक + अम् च युज् + णिच् + लोट् + सिप् ।"
        assertEquals(6L, assertIs<SanskritValue.Sankhya>(last(source)).value)
    }

    @Test fun `a list and a number are neither added nor joined`() {
        val failure = assertIs<ExecutionResult.Failure>(PaniniVM().evalScript(list +
            "दत्त + अम् त्रि + शस् च सम् + युज् + णिच् + लोट् + सिप् ।").last())
        assertEquals("NO_MATCHING_OPERATION", failure.diagnostic?.code)
    }
}
