package dev.panini.execution

import java.io.File
import kotlin.test.Test
import kotlin.test.assertEquals

class RepeatedConditionsTest {
    private val equal = "अङ्क + सुँ एक + टा सम + सुँ असँ + लट् + तिप्"
    private val more = "अङ्क + सुँ एक + ङसिँ अधिक + सुँ असँ + लट् + तिप्"
    private val print = "एक + अम् मुद्र् + णिच् + लोट् + सिप्"

    private fun repeated(source: String) = PrakriyaScriptValidator.validate(source).filter { it.code == RepeatedConditions.CODE }

    private fun chain(vararg tests: String) = tests.joinToString(" अन्यथा ", postfix = " अन्यथा $print ।") { "यदि $it तर्हि $print" }

    @Test fun `a test made twice in one chain is reported once at the second`() {
        val source = chain(equal, more, equal)
        assertEquals(source.lastIndexOf(equal), repeated(source).single().offset)
    }

    @Test fun `different tests and separate sentences are sound`() {
        assertEquals(emptyList(), repeated(chain(equal, more)))
        assertEquals(emptyList(), repeated(chain(equal) + "\n" + chain(equal)))
    }

    @Test fun `no example repeats a condition`() {
        val root = generateSequence(File("").absoluteFile) { it.parentFile }.first { File(it, "examples").isDirectory }
        assertEquals(emptyList(), listOf("examples", "projects").flatMap { File(root, it).walkTopDown().filter { f -> f.extension == "pvm" }.toList() }
            .flatMap { file -> repeated(file.readText()).map { file.name } })
    }
}
