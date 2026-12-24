package dev.panini.compiler

import dev.panini.execution.ExecutionResult
import dev.panini.execution.OutputKind
import dev.panini.execution.PaniniVM
import java.io.ByteArrayOutputStream
import java.io.PrintStream
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

/** A present participle in the locative absolute (2.3.37) marks a loop step: the action runs in each step in which the name grew. */
@org.junit.jupiter.api.parallel.Isolated("captures System.out")
class WhileStepTest {
    private val loop = "अङ्क + सुँ एक + सुँ भू + लोट् + तिप् ।\nगणन + सुँ शून्य + सुँ भू + लोट् + तिप् ।\n" +
        "यावत् गणन + सुँ पञ्चन् + भ्यस् न्यून + सुँ असँ + लट् + तिप् तावत् अथ\n" +
        "    गणन + अम् एक + टा वृधुँ + णिच् + लोट् + सिप् ।\n" +
        "    यदि गणन + सुँ त्रि + भिस् सम + सुँ असँ + लट् + तिप् तर्हि अङ्क + अम् द्वि + भ्याम् वृधुँ + णिच् + लोट् + सिप् ।\n" +
        "    अङ्क + ङि वृधुँ + शानच् + ङि अङ्क + अम् मुद्र् + णिच् + लोट् + सिप् ।\nइति ।\n"

    private fun compiledOutput(source: String, name: String): String {
        val captured = ByteArrayOutputStream()
        val original = System.out
        System.setOut(PrintStream(captured, true, "UTF-8"))
        try { BytecodeCompiler.compileAndLoad(source, name).getMethod("execute").invoke(null) } finally { System.setOut(original) }
        return captured.toString("UTF-8").trim()
    }

    @Test fun `the action runs only in the step in which the name grew, in both backends`() {
        val printed = PaniniVM().evalScript(loop).filterIsInstance<ExecutionResult.Success>().filter { it.outputKind == OutputKind.CONSOLE }.map { it.value }
        assertEquals(listOf("त्रीणि"), printed)
        assertEquals("त्रीणि", compiledOutput(loop, "WhileStepGrew"))
    }

    @Test fun `outside a loop there is no step`() {
        val failure = PaniniVM().evalScript("अङ्क + सुँ एक + सुँ भू + लोट् + तिप् ।\nअङ्क + ङि वृधुँ + शानच् + ङि अङ्क + अम् मुद्र् + णिच् + लोट् + सिप् ।\n").last()
        assertTrue(failure is ExecutionResult.Failure && failure.message.contains("पुनरावृत्तेः बहिः"), failure.toString())
    }
}
