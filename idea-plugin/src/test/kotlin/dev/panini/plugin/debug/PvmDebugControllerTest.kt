package dev.panini.plugin.debug

import dev.panini.execution.ExecutionResult
import dev.panini.execution.PaniniVM
import dev.panini.execution.ProgramStopped
import java.io.File
import java.util.concurrent.LinkedBlockingQueue
import java.util.concurrent.TimeUnit
import kotlin.concurrent.thread
import kotlin.io.path.createTempDirectory
import kotlin.test.AfterTest
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertNotNull
import kotlin.test.assertNull
import kotlin.test.assertTrue
import dev.panini.plugin.debug.PvmDebugController.Line
import dev.panini.plugin.debug.PvmDebugController.Step

class PvmDebugControllerTest {
    private val folder = createTempDirectory("pvm-debug").toFile()
    private val file = File(folder, "p.pvm").absoluteFile
    @AfterTest fun clean() { folder.deleteRecursively() }

    private val procedure = """
        परीक्षण + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
            मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।
            मान + अम् एक + टा वृधुँ + णिच् + लोट् + सिप् ॥
        पञ्चन् + शस् अङ्क + ङि स्था + णिच् + लोट् + सिप् ।
        नवन् + शस् परीक्षण + टा कृ + लोट् + सिप् ।
        फल + अम् मुद्र् + णिच् + लोट् + सिप् ।
    """.trimIndent()

    private inner class Run(source: String, breakpoints: List<Int>) {
        val pauses = LinkedBlockingQueue<PvmDebugController.Pause>()
        val controller = PvmDebugController(file) { pauses.add(it) }
        @Volatile var error: Throwable? = null
        @Volatile var results: List<ExecutionResult>? = null
        val program: Thread

        init {
            file.writeText(source)
            breakpoints.forEach { controller.addBreakpoint(Line(file, it)) }
            program = thread(isDaemon = true) {
                val vm = PaniniVM()
                runCatching { vm.evalFile(file, sessionKey = "debug", scope = vm.defaultScope.copy(observer = controller), persistSession = false) }
                    .onSuccess { results = it }.onFailure { error = it }
            }
        }

        fun next(): PvmDebugController.Pause = assertNotNull(pauses.poll(60, TimeUnit.SECONDS), "The program did not pause: $error $results")
        fun end() { program.join(60_000); assertTrue(!program.isAlive); assertNull(pauses.poll()) }
    }

    private val PvmDebugController.Pause.line get() = frames.first().place?.line

    @Test fun `a breakpoint holds the program and steps go into, over and out of a call`() {
        val run = Run(procedure, listOf(3))
        val first = run.next()
        assertEquals(3, first.line)
        assertEquals(Line(file, 3), first.breakpoint)
        run.controller.resume(Step.OVER)
        val call = run.next()
        assertEquals(4, call.line)
        assertTrue("अङ्क" in call.frames.first().values.keys, "${call.frames.first().values}")
        run.controller.resume(Step.INTO)
        val inside = run.next()
        assertEquals(2, inside.frames.size)
        assertTrue(inside.line in 1..2, "${inside.line}")
        assertNotNull(inside.frames.first().name)
        assertEquals(4, inside.frames[1].place?.line)
        run.controller.resume(Step.OUT)
        val after = run.next()
        assertEquals(5, after.line)
        assertEquals(1, after.frames.size)
        run.controller.resume(Step.RUN)
        run.end()
        assertTrue(assertNotNull(run.results).none { it is ExecutionResult.Failure }, "${run.results}")
    }

    @Test fun `stepping over a call does not stop in it, and running to a line does`() {
        val run = Run(procedure, listOf(4))
        run.next()
        run.controller.resume(Step.OVER)
        assertEquals(5, run.next().line)
        run.controller.resume(Step.RUN)
        run.end()
        val again = Run(procedure, listOf(3))
        again.next()
        again.controller.resume(Step.RUN, Line(file, 5))
        assertEquals(5, again.next().line)
        again.controller.resume(Step.RUN)
        again.end()
    }

    @Test fun `stop ends a program that would never end`() {
        val run = Run("शून्य + अम् अङ्क + ङि स्था + णिच् + लोट् + सिप् ।\nयावत् अङ्क + सुँ दशन् + भ्यस् न्यून + सुँ असँ + लट् + तिप् तावत् अथ\n" +
            "    शून्य + अम् अङ्क + ङि स्था + णिच् + लोट् + सिप् ।\nइति ।", listOf(2))
        assertEquals(2, run.next().line)
        run.controller.stop()
        run.end()
        assertTrue(run.error is ProgramStopped, "${run.error} ${run.results}")
    }

    private val loop = """
        पञ्चन् + शस् अङ्क + ङि स्था + णिच् + लोट् + सिप् ।
        यावत् अङ्क + सुँ अष्टन् + भ्यस् न्यून + सुँ असँ + लट् + तिप् तावत् अथ
            अङ्क + अम् एक + टा वृधुँ + णिच् + लोट् + सिप् ।
        इति ।
        अङ्क + अम् मुद्र् + णिच् + लोट् + सिप् ।
    """.trimIndent()

    @Test fun `a breakpoint with a condition holds only where it is met and a changed value counts`() {
        file.writeText(loop)
        val held = dev.panini.execution.HeldProgram()
        val pauses = LinkedBlockingQueue<PvmDebugController.Pause>()
        val controller = PvmDebugController(file, { _, stop -> held.holds("अङ्क + सुँ सप्तन् + भिस् सम + सुँ असँ + लट् + तिप्", stop.values).getOrThrow() }) { pauses.add(it) }
        controller.addBreakpoint(Line(file, 2))
        var results: List<ExecutionResult> = emptyList()
        val program = thread(isDaemon = true) {
            val vm = PaniniVM()
            results = vm.evalFile(file, sessionKey = "c", scope = vm.defaultScope.copy(observer = controller), persistSession = false)
        }
        val frame = assertNotNull(pauses.poll(30, TimeUnit.SECONDS)).frames.first()
        assertEquals("सप्त", frame.values.getValue("अङ्क").toDisplayText())
        assertEquals(true, frame.condition?.held)
        assertTrue(frame.change("अङ्क", held.value("20", emptyMap()).getOrThrow()))
        controller.resume(Step.RUN)
        program.join(30_000)
        assertTrue(pauses.isEmpty())
        assertEquals("एकविंशतिः", (results.last() as ExecutionResult.Success).value)
    }

    @Test fun `stepping over a loop's body comes back to its condition`() {
        file.writeText(loop)
        val pauses = LinkedBlockingQueue<PvmDebugController.Pause>()
        val controller = PvmDebugController(file) { pauses.add(it) }
        controller.addBreakpoint(Line(file, 2))
        val program = thread(isDaemon = true) {
            val vm = PaniniVM()
            runCatching { vm.evalFile(file, sessionKey = "s", scope = vm.defaultScope.copy(observer = controller), persistSession = false) }
        }
        fun line() = assertNotNull(pauses.poll(30, TimeUnit.SECONDS)).frames.first().place?.line
        assertEquals(2, line())
        controller.resume(Step.OVER)
        assertEquals(1, line())
        controller.resume(Step.OVER)
        assertEquals(2, line())
        controller.stop()
        program.join(30_000)
    }

    @Test fun `a name is shown on the lines near that have it`() {
        assertEquals(listOf(0, 1, 2), PvmDebugLines.of(loop, 3, "अङ्क"))
    }
}
