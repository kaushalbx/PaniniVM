package dev.panini.compiler

import dev.panini.execution.ExecutionResult
import dev.panini.execution.PaniniVM
import dev.panini.execution.SanskritValue
import kotlin.test.Test
import kotlin.test.assertEquals

/** ऋण, a debt, is a negative number: written ऋण-त्रि + जस्, shown ऋण-त्रीणि, the same in both backends. */
class NegativeNumberParityTest {
    private var counter = 0

    private fun lastOfBoth(source: String): Pair<String, String> {
        val results = PaniniVM().evalScript(source)
        val interpreted = (results.last() as? ExecutionResult.Success)?.value ?: results.last().toString()
        @Suppress("UNCHECKED_CAST")
        val compiled = (BytecodeCompiler.compileAndLoad(source, "Negative${counter++}").getMethod("execute")
            .invoke(null) as Map<String, SanskritValue>).getValue("LastResult").toDisplayText()
        return interpreted to compiled
    }

    @Test fun `subtracting past zero gives a debt`() = assertEquals("ऋण-त्रीणि" to "ऋण-त्रीणि",
        lastOfBoth("द्वि + औट् पञ्चन् + शस् च वि + युज् + णिच् + लोट् + सिप् ।"))

    @Test fun `a written debt adds like any number`() = assertEquals("द्वे" to "द्वे",
        lastOfBoth("ऋण-त्रि + शस् पञ्चन् + शस् च युज् + णिच् + लोट् + सिप् ।"))

    @Test fun `debts sort below zero and keep their written form`() = assertEquals(
        "[ऋण-पञ्चन्, ऋण-द्वि, एक]" to "[ऋण-पञ्चन्, ऋण-द्वि, एक]",
        lastOfBoth("ऋण-द्वि + औ एक + सुँ ऋण-पञ्चन् + जस् इति सूची + सुँ असँ + लट् + तिप् ।\n" +
            "सूची + अम् अनु + क्रमुँ + णिच् + लोट् + सिप् ।"))

    @Test fun `a debt of one is less than zero`() = assertEquals("सत्यम्" to "सत्यम्",
        lastOfBoth("यदि ऋण-एक + सुँ शून्य + ङसिँ न्यून + सुँ असँ + लट् + तिप् तर्हि सत्य + अम् मुद्र् + णिच् + लोट् + सिप् ।"))
}
