package dev.panini.execution

import kotlin.test.Test
import kotlin.test.assertEquals

/** PVM source against the Sanskrit it should say, in `pvm_form_benchmark.txt`, which is written from the grammars and never from the engine. */
class PvmFormBenchmarkTest {
    @Test fun `every sentence is right`() {
        val rows = javaClass.getResource("/pvm_form_benchmark.txt")!!.readText().lines().filter { it.isNotBlank() && !it.startsWith("#") }
        val wrong = rows.mapNotNull { row ->
            val (source, expected) = row.split(" => ")
            val said = runCatching { PvmUktiSadhaka().certify("$source ।").map { it.surface } }.getOrElse { listOf("! ${it.message}") }
            val wanted = expected.split(" ").map { it.split("/") }
            if (said.size == wanted.size && said.zip(wanted).all { (word, right) -> word in right }) null else "$source: ${said.joinToString(" ")}, not $expected"
        }
        assertEquals("", wrong.joinToString("\n"), "${rows.size - wrong.size} of ${rows.size} right")
    }
}
