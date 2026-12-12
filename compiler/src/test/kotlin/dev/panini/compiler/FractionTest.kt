package dev.panini.compiler

import dev.panini.execution.ExecutionResult
import dev.panini.execution.OutputKind
import dev.panini.execution.PaniniVM
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/** भिन्न in both forms, भाग and अंश, the same in both backends. */
class FractionTest {
    private val show = "मुद्र् + णिच् + लोट् + सिप्"
    private var next = 0

    private fun assertPrints(expected: List<String>, source: String) {
        val results = PaniniVM().evalScript(source)
        assertTrue(results.none { it !is ExecutionResult.Success }, "$results")
        assertEquals(expected, results.filterIsInstance<ExecutionResult.Success>()
            .filter { it.outputKind == OutputKind.CONSOLE }.map { it.value }, "interpreter")
        assertEquals(expected, PaniniRuntime.captureConsole<Any?> {
            BytecodeCompiler.compileAndLoad(source, "Fraction${next++}").getMethod("execute").invoke(null)
        }.second, "compiler")
    }

    @Test fun `भाग and अंश name the same parts`() = assertPrints(
        listOf("त्रिभागः", "त्रिभागः", "पादः", "पादः", "अर्धम्", "त्रयः चतुर्भागाः", "त्रयः चतुर्भागाः"),
        "त्रि-भाग + अम् $show ।\nत्रि-अंश + अम् $show ।\nचतुर्थ-अंश + अम् $show ।\nपाद + अम् $show ।\nअर्ध + अम् $show ।\n" +
            "त्रि + शस् चतुर्-भाग + शस् $show ।\nत्रि + शस् चतुर्थ-अंश + शस् $show ।")

    @Test fun `a part of a value`() = assertPrints(listOf("चत्वारि", "चत्वारि चत्वारः पञ्चभागाः च"),
        "द्वि + दशन् + शस् अङ्क + ङि स्था + णिच् + लोट् + सिप् ।\nअङ्क + ङस् त्रि-भाग + अम् $show ।\n" +
            "अङ्क + ङस् द्वि + औट् पञ्चन्-भाग + औट् $show ।")

    @Test fun `exact division and arithmetic`() = assertPrints(listOf("त्रीणि अर्धम् च", "त्रयः चतुर्भागाः", "एकम्", "द्वे"),
        "सप्तन् + आम् द्वि + ओस् च भिन्न + अम् $show ।\n" +
            "अर्ध + अम् पाद + अम् च युज् + णिच् + लोट् + सिप् ततः $show ।\n" +
            "त्रि-भाग + अम् त्रि + शस् च गुण + णिच् + लोट् + सिप् ततः $show ।\n" +
            "अष्टन् + आम् चतुर् + आम् च भिन्न + अम् $show ।")

    @Test fun `whole numbers with a part`() = assertPrints(listOf("द्वे अर्धम् च", "एकम् पादः च", "द्वे त्रयः चतुर्भागाः च", "त्रिभागः"),
        "सार्ध + द्वि + शस् $show ।\nसपाद + एक + अम् $show ।\nपादोन + त्रि + शस् $show ।\nतृतीय-अंश + अम् $show ।")

    @Test fun `a fraction by zero is an error`() {
        assertTrue(PaniniVM().evalScript("सप्तन् + आम् शून्य + ङस् च भिन्न + अम् $show ।").last() is ExecutionResult.Failure)
    }
}
