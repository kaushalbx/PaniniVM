package dev.panini.execution

import java.io.File
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertTrue

class UnreachableStatementsTest {
    private val stop = "वि + रमुँ + लोट् + सिप्"
    private val print = "एक + अम् मुद्र् + णिच् + लोट् + सिप्"
    private val header = "गणन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n"
    private val result = "फल + सुँ एक + सुँ असँ + लट् + तिप्"
    private val test = "यदि द्वि + औ एक + टा सम + सुँ असँ + लट् + तिप् तर्हि"

    private fun unreachable(source: String): List<String> {
        val all = PrakriyaScriptValidator.validate(source)
        assertTrue(all.none { it.code == "INVALID_SOURCE" }, all.toString())
        return all.filter { it.code == UnreachableStatements.CODE }.onEach {
            assertEquals(PrakriyaDiagnosticSeverity.WARNING, it.severity)
            assertEquals(it.offendingText, source.substring(it.span.start, it.span.endExclusive))
        }.map { it.offendingText }
    }

    @Test
    fun `an action after a script stop is reported and located`() {
        val second = "द्वि + औट् मुद्र् + णिच् + लोट् + सिप्"
        assertEquals(listOf(second), unreachable("$print ।\n$stop ।\n$second ।\n$print ।"))
        assertEquals(emptyList(), unreachable("$print ।\n$stop ।"))
    }

    @Test
    fun `an action after a procedure result is reported`() {
        assertEquals(listOf(print), unreachable("$header$result ।\n$print ॥"))
        assertEquals(emptyList(), unreachable("$header$print ।\n$result ॥"))
        // Outside a procedure the same sentence is only a statement.
        assertEquals(emptyList(), unreachable("$result ।\n$print ।"))
    }

    @Test
    fun `a condition leaves only when both of its branches do`() {
        assertEquals(emptyList(), unreachable("$header$test $result ।\n$print ॥"))
        assertEquals(listOf(print), unreachable("$header$test $result अन्यथा $result ।\n$print ॥"))
    }

    @Test
    fun `a result inside a loop does not hide what follows the loop`() {
        val loop = "सूची + ङस् सदस्य + अम् प्रति $result ।"
        assertEquals(emptyList(), unreachable("$header$loop\n$print ॥"))
    }

    @Test
    fun `a loop stop hides the rest of its own body only`() {
        val loop = "सूची + ङस् सदस्य + अम् प्रति स्था + लोट् + सिप् ततः $print ।"
        assertEquals(listOf(print), unreachable("$loop\n$print ।"))
    }

    @Test
    fun `no example has an unreachable action`() {
        val root = generateSequence(File("").absoluteFile) { it.parentFile }.first { File(it, "examples").isDirectory }
        val found = File(root, "examples").walkTopDown().filter { it.extension == "pvm" }.flatMap { file ->
            PrakriyaScriptValidator.validate(file.readText()).filter { it.code == UnreachableStatements.CODE }
                .map { "${file.name}: ${it.offendingText}" }
        }.toList()
        assertEquals(emptyList(), found)
    }
}
