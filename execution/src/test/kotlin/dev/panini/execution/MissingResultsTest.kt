package dev.panini.execution

import java.io.File
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertTrue

class MissingResultsTest {
    private val typed = "परीक्षण + सुँ नाम प्रक्रिया + सुँ सङ्ख्या + अम् जन् + णिच् + लट् + तिप् ।\n" +
        "अङ्क + सुँ नाम मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।\n"
    private val test = "यदि अङ्क + सुँ पञ्चन् + भ्यस् अधिक + सुँ असँ + लट् + तिप् तर्हि"
    private val add = "अङ्क + अम् एक + अम् च युज् + णिच् + लोट् + सिप्"

    private fun missing(source: String) = PrakriyaScriptValidator.validate(source).filter { it.code == MissingResults.CODE }

    @Test fun `a declared result left out by a failed condition is reported`() {
        val source = "$typed$test $add ॥\n"
        val found = missing(source).single()
        assertEquals(PrakriyaDiagnosticSeverity.WARNING, found.severity)
        assertTrue("परीक्षण" in found.message)
        // The call it warns of does fail.
        assertIs<ExecutionResult.Failure>(PaniniVM().evalScript("${source}द्वि + औट् परीक्षण + टा डुकृञ् + उ + लोट् + सिप् ।").last())
    }

    @Test fun `an alternate or an undeclared result is sound`() {
        assertEquals(emptyList(), missing("$typed$test $add अन्यथा $add ॥\n"))
        assertEquals(emptyList(), missing("$typed$test $add ।\n$add ॥\n"))
        assertEquals(emptyList(), missing("परीक्षण + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n$test $add ॥\n"))
    }

    @Test fun `no example leaves out a declared result`() {
        val found = listOf("examples", "projects").map { name ->
            generateSequence(File("").absoluteFile) { it.parentFile }.map { File(it, name) }.first { it.isDirectory }
        }.flatMap { it.walkTopDown().filter { file -> file.extension == "pvm" }.toList() }
            .flatMap { file -> missing(file.readText()).map { "${file.name}: ${it.message}" } }
        assertEquals(emptyList(), found)
    }

    @Test fun `an unlicensed participant is named as written, not by its internal form`() {
        val failure = assertIs<ExecutionResult.Failure>(
            PaniniVM().evalScript("द्वि + ओस् पञ्चन् + भिस् मुद्र् + णिच् + लोट् + सिप् ।").last())
        assertTrue("Pada(" !in failure.message && "द्वि" in failure.message, failure.message)
    }
}
