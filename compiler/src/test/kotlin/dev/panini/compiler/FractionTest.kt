package dev.panini.compiler

import dev.panini.execution.ExecutionResult
import dev.panini.execution.OutputKind
import dev.panini.execution.PaniniVM
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/** भिन्न as two words, an ordinal with भाग or अंश, and अर्ध and पाद, the same in both backends. */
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

    @Test fun `an ordinal with भाग or अंश names a part`() = assertPrints(
        listOf("तृतीयः भागः", "तृतीयः भागः", "पादः", "अर्धम्", "त्रयः चतुर्थाः भागाः", "द्वौ तृतीयौ भागौ"),
        "त्रि + तीय + अम् भाग + अम् $show ।\nत्रि + तीय + अम् अंश + अम् $show ।\nचतुर् + थ + अम् अंश + अम् $show ।\n" +
            "अर्ध + अम् $show ।\nत्रि + शस् चतुर् + थ + शस् भाग + शस् $show ।\nद्वि + औट् त्रि + तीय + औट् भाग + औट् $show ।")

    @Test fun `a part of a value`() = assertPrints(listOf("चत्वारि", "चत्वारि चत्वारः पञ्चमाः भागाः च"),
        "द्वि + दशन् + शस् अङ्क + ङि स्था + णिच् + लोट् + सिप् ।\nअङ्क + ङस् त्रि + तीय + अम् भाग + अम् $show ।\n" +
            "अङ्क + ङस् द्वि + औट् पञ्चन् + म + औट् भाग + औट् $show ।")

    @Test fun `exact division and arithmetic`() = assertPrints(listOf("त्रीणि अर्धम् च", "त्रयः चतुर्थाः भागाः", "एकम्", "द्वे"),
        "सप्तन् + आम् द्वि + ओस् च भिन्न + अम् $show ।\n" +
            "अर्ध + अम् पाद + अम् च युज् + णिच् + लोट् + सिप् ततः $show ।\n" +
            "त्रि + तीय + अम् भाग + अम् त्रि + शस् च गुण + णिच् + लोट् + सिप् ततः $show ।\n" +
            "अष्टन् + आम् चतुर् + आम् च भिन्न + अम् $show ।")

    @Test fun `whole numbers with a part`() = assertPrints(listOf("द्वे अर्धम् च", "एकम् पादः च", "द्वे त्रयः चतुर्थाः भागाः च"),
        "सार्ध + द्वि + शस् $show ।\nसपाद + एक + अम् $show ।\nपादोन + त्रि + शस् $show ।")

    @Test fun `fractions are numbers in lists and comparisons`() {
        val list = "एक + सुँ अर्ध + सुँ पाद + सुँ इति दत्त + सुँ नाम सङ्ख्या + आम् सूची + सुँ असँ + लट् + तिप् ।\n"
        assertPrints(listOf("[एक, अर्धम्, पादः]", "एकम् त्रयः चतुर्थाः भागाः च", "[पादः, अर्धम्, एक]", "[पादः]", "सत्यम्"), list +
            "दत्त + अम् $show ।\nदत्त + ङस् योग + अम् $show ।\n" +
            "दत्त + अम् अनु + क्रमुँ + णिच् + लोट् + सिप् ततः $show ।\n" +
            "दत्त + ङि यद् + जस् अर्ध + ङसिँ न्यून + जस् असँ + लट् + झि तद् + शस् $show ।\n" +
            "यदि अर्ध + सुँ पाद + ङसिँ अधिक + सुँ असँ + लट् + तिप् तर्हि सत्य + अम् $show ।\n" +
            "अर्ध + सुँ पाद + ङसिँ अधिक + सुँ भू + लिङ् + तिप् ।")
    }

    @Test fun `a fraction by zero is an error`() {
        assertTrue(PaniniVM().evalScript("सप्तन् + आम् शून्य + ङस् च भिन्न + अम् $show ।").last() is ExecutionResult.Failure)
    }
}
