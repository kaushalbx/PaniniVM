package dev.panini.cli

import dev.panini.execution.ScriptWarnings
import java.io.File
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class ScriptWarningsTest {
    private val print = "एक + अम् मुद्र् + णिच् + लोट् + सिप् ।"

    private fun warnings(source: String): List<String> {
        val file = File.createTempFile("warn", ".pvm").apply { writeText(source); deleteOnExit() }
        return ScriptWarnings.of(file)
    }

    @Test fun `a warning names its line and column`() {
        val found = warnings("$print\nवि + रमुँ + लोट् + सिप् ।\n$print\n").single()
        assertTrue(":3:1: warning UNREACHABLE_STATEMENT" in found, found)
    }

    @Test fun `a sound or an unreadable program has no warnings`() {
        assertEquals(emptyList(), warnings(print))
        assertEquals(emptyList(), warnings("+ +"))
    }
}
