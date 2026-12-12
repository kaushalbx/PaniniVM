package dev.panini.compiler

import dev.panini.execution.ExecutionResult
import dev.panini.execution.OutputKind
import dev.panini.execution.PaniniVM
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/** अथ … । … । इति: several sentences as one body. */
class BlockTest {
    private val show = { word: String -> "$word + अम् मुद्र् + णिच् + लोट् + सिप्" }
    private val place = "स्था + णिच् + लोट् + सिप्"
    private val more = "अङ्क + अम् एक + अम् च युज् + णिच् + क्त्वा अङ्क + ङि $place"
    private val start = "शून्य + अम् अङ्क + ङि $place ।\n"
    private val below = { limit: String -> "यावत् अङ्क + सुँ $limit न्यून + सुँ असँ + लट् + तिप् तावत्" }
    private var next = 0

    private fun assertPrints(expected: List<String>, source: String) {
        val results = PaniniVM().evalScript(source)
        assertTrue(results.none { it !is ExecutionResult.Success }, "$results")
        assertEquals(expected, results.filterIsInstance<ExecutionResult.Success>()
            .filter { it.outputKind == OutputKind.CONSOLE }.map { it.value }, "interpreter")
        assertEquals(expected, PaniniRuntime.captureConsole<Any?> {
            BytecodeCompiler.compileAndLoad(source, "Block${next++}").getMethod("execute").invoke(null)
        }.second, "compiler")
    }

    @Test fun `a loop runs every sentence of its block`() = assertPrints(listOf("शून्य", "एकम्", "द्वे"),
        start + "${below("द्वि + भ्याम्")} अथ ${show("अङ्क")} । $more । इति ।\n${show("अङ्क")} ।")

    @Test fun `a branch and its alternate may be blocks`() {
        val source = { number: String -> "$number अङ्क + ङि $place ।\nयदि अङ्क + सुँ एक + टा सम + सुँ असँ + लट् + तिप् " +
            "तर्हि अथ ${show("एक")} । ${show("अङ्क")} । इति अन्यथा अथ ${show("अङ्क")} । ${show("एक")} । इति ।" }
        assertPrints(listOf("एक", "एक"), source("एक + अम्"))
        assertPrints(listOf("शून्य", "एक"), source("शून्य + अम्"))
    }

    @Test fun `blocks nest and hold whole sentences`() = assertPrints(listOf("शून्य", "एकम्"),
        start + "${below("एक + ङसिँ")} अथ यदि अङ्क + सुँ शून्य + टा सम + सुँ असँ + लट् + तिप् " +
            "तर्हि अथ ${show("अङ्क")} । $more । इति । ${show("अङ्क")} । इति ।")

    @Test fun `तिष्ठ skips the rest of a block`() = assertPrints(listOf("शून्य"),
        start + "${below("द्वि + भ्याम्")} अथ ${show("अङ्क")} । स्था + लोट् + सिप् । $more । इति ।")

    @Test fun `each member may run a block`() = assertPrints(listOf("एक", "त्रि", "द्वि", "त्रि"),
        "एक + सुँ द्वि + औ इति सूची + सुँ असँ + लट् + तिप् ।\n" +
            "सूची + ङस् सदस्य + अम् प्रति अथ ${show("सदस्य")} । ${show("त्रि").replace("अम् मुद्र्", "शस् मुद्र्")} । इति ।")

    @Test fun `a procedure may end with a block`() = assertPrints(listOf("शून्य", "एकम्"),
        "गणन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n${below("द्वि + भ्याम्")} अथ ${show("अङ्क")} । $more । इति ॥\n" +
            start + "गणन + टा डुकृञ् + उ + लोट् + सिप् ।")

    @Test fun `a block is rendered as written`() {
        val file = kotlin.io.path.createTempDirectory("pvm-block").toFile().resolve("block.pvm").apply { writeText(start + "${below("द्वि + भ्याम्")} अथ ${show("अङ्क")} । $more । इति ।") }
        val rendered = dev.panini.execution.PvmReadableSanskrit.renderPath(file).single().readText()
        assertTrue("तावत् अथ|    अङ्कं मुद्रय ।|    अङ्कम् एकं च योजयित्वा अङ्के स्थापय ।|इति ।" in rendered.lines().joinToString("|"), rendered)
    }
}
