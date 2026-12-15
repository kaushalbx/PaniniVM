package dev.panini.execution

import java.io.File
import kotlin.test.Test
import kotlin.test.assertEquals

class EarlyReadsTest {
    private val print = "रहस्य + अम् मुद्र् + णिच् + लोट् + सिप् ।"
    private val store = "द्वि + औट् त्रि + शस् च युज् + णिच् + क्त्वा रहस्य + ङि स्था + णिच् + लोट् + सिप् ।"

    private fun early(source: String) = PrakriyaScriptValidator.validate(source).filter { it.code == EarlyReads.CODE }

    @Test fun `a name read before the sentence that sets it is reported at the read`() {
        val found = early("$print\n$store\n$print").single()
        assertEquals(0, found.offset)
        assertEquals("रहस्य + अम्", found.offendingText)
    }

    @Test fun `a name read after it is set is sound`() {
        assertEquals(emptyList(), early("$store\n$print"))
    }

    @Test fun `a word the script never sets stands for itself`() {
        assertEquals(emptyList(), early(print))
    }

    @Test fun `a wrongly written numeral does not stop the check`() {
        assertEquals(emptyList(), early("त्रयोदशन् + शस् अङ्क + ङि स्था + णिच् + लोट् + सिप् ।"))
    }

    @Test fun `no example reads a name early`() {
        val root = generateSequence(File("").absoluteFile) { it.parentFile }.first { File(it, "examples").isDirectory }
        assertEquals(emptyList(), listOf("examples", "projects").flatMap { File(root, it).walkTopDown().filter { f -> f.extension == "pvm" }.toList() }
            .flatMap { file -> early(file.readText()).map { "${file.name}: ${it.offendingText}" } })
    }
}
