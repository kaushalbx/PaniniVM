package dev.panini.execution

import java.io.File
import kotlin.io.path.createTempDirectory
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertTrue

/** A debugger is told of each sentence once, in order, with its place and values; a test runner hears each check. */
class ExecutionObserverTest {
    private val place = "पञ्चन् + शस् अङ्क + ङि स्था + णिच् + लोट् + सिप् ।"
    private fun check(number: String) = "अङ्क + सुँ $number + भिस् सम + सुँ भू + लिङ् + तिप् ।"

    private class Trace(private val source: String) : ExecutionObserver {
        val events = mutableListOf<String>()
        val stops = mutableListOf<SentenceStop>()
        override fun beforeSentence(stop: SentenceStop) {
            stop.values
            stops += stop
            events += "${source.take(stop.span.start).count { it == '\n' } + 1}"
        }
        override fun procedureEntered(name: String) { events += "enter" }
        override fun procedureLeft(name: String) { events += "leave" }
    }

    private fun trace(source: String): Trace = Trace(source).also { trace ->
        val vm = PaniniVM()
        val results = vm.evalScript(source, sessionKey = "observer", scope = vm.defaultScope.copy(observer = trace))
        assertTrue(results.none { it is ExecutionResult.Failure }, "$results")
    }

    @Test fun `each sentence is announced once with the values set before it`() {
        val seen = trace("$place\nअङ्क + अम् एक + टा वृधुँ + णिच् + लोट् + सिप् ।\nअङ्क + अम् मुद्र् + णिच् + लोट् + सिप् ।")
        assertEquals(listOf("1", "2", "3"), seen.events)
        assertEquals(null, seen.stops[0].values["अङ्क"])
        assertNotNull(seen.stops[1].values["अङ्क"])
        assertNotNull(seen.stops[2].values["अङ्क"])
        assertTrue(seen.stops[2].values.keys.none { it.startsWith("__") || it == "LastResult" }, "${seen.stops[2].values.keys}")
    }

    @Test fun `a loop is announced once and its body at every turn`() {
        val seen = trace("$place\nयावत् अङ्क + सुँ सप्तन् + भ्यस् न्यून + सुँ असँ + लट् + तिप् तावत् अथ\n" +
            "    अङ्क + अम् एक + टा वृधुँ + णिच् + लोट् + सिप् ।\nइति ।\nअङ्क + अम् मुद्र् + णिच् + लोट् + सिप् ।")
        assertEquals(listOf("1", "2", "3", "3", "5"), seen.events)
    }

    @Test fun `a procedure is entered and left around its sentences`() {
        val source = """
            गण + ल्युट् + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
                पञ्चन् + शस् मुद्र् + णिच् + लोट् + सिप् ॥
            गण + ल्युट् + टा कृ + लोट् + सिप् ।
        """.trimIndent()
        assertEquals(listOf("3", "enter", "2", "leave"), trace(source).events)
    }

    @Test fun `every check is judged and one that fails does not stop the rest`() {
        val dir = createTempDirectory("pvm-checks").toFile()
        val file = File(dir, "p.pvm").apply { writeText("$place\n${check("षष्")}\n# a note\n${check("पञ्चन्")}\n") }
        val report = ProgramChecks.run(file)
        assertEquals(listOf(2 to ProgramChecks.Outcome.FAILED, 4 to ProgramChecks.Outcome.HELD), report.checks.map { it.line to it.outcome })
        assertEquals(null, report.error)
        assertTrue(!report.passed && "षष्" in report.firstFailure.orEmpty())
        file.writeText("$place\n${check("षष्").removeSuffix(" ।")} अन्यथा शून्य + अम् मुद्र् + णिच् + लोट् + सिप् ।\n")
        val handled = ProgramChecks.run(file)
        assertTrue(handled.passed && handled.checks.isEmpty(), "$handled")
        file.writeText("$place\nअज्ञात + अम् मुद्र् + णिच् + लोट् + सिप् ।\nफल + अम् शून्य + टा वि + भजँ + लोट् + सिप् ।\n${check("पञ्चन्")}\n")
        val stopped = ProgramChecks.run(file)
        assertEquals(ProgramChecks.Outcome.NOT_REACHED, stopped.checks.single().outcome, "$stopped")
        assertNotNull(stopped.error)
        dir.deleteRecursively()
    }
}
