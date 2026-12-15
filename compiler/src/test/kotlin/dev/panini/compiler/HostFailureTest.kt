package dev.panini.compiler

import dev.panini.execution.Documents
import dev.panini.execution.ExecutionResult
import dev.panini.execution.HostDiagnostics
import dev.panini.execution.HostException
import dev.panini.execution.PaniniVM
import dev.panini.execution.SanskritValue
import java.io.File
import java.lang.reflect.InvocationTargetException
import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertFailsWith
import kotlin.test.assertIs
import kotlin.test.assertTrue

class HostFailureTest {
    private fun <T> inFolder(block: (File) -> T): T {
        val folder = kotlin.io.path.createTempDirectory("pvm-host").toFile()
        try { return Documents.within(folder) { block(folder) } } finally { folder.deleteRecursively() }
    }

    private fun compiledFailure(source: String, name: String): CompiledPaniniExecutionException {
        val bytes = BytecodeCompiler.compile(source, name)
        val type = object : ClassLoader(javaClass.classLoader) {
            fun load(): Class<*> = defineClass(name, bytes, 0, bytes.size)
        }.load()
        var error: Throwable? = assertFailsWith<InvocationTargetException> {
            type.getMethod("execute", Map::class.java).invoke(null, emptyMap<String, SanskritValue>())
        }
        while (error != null && error !is CompiledPaniniExecutionException) error = error.cause
        return assertIs(error)
    }

    private fun assertFailsAlike(code: String, source: String, name: String) {
        val interpreted = assertIs<ExecutionResult.Failure>(PaniniVM().evalScript(source).last())
        val compiled = compiledFailure(source, name)
        assertEquals(code, interpreted.diagnostic?.code, interpreted.message)
        assertEquals(code, compiled.diagnostic?.code, compiled.message)
        assertEquals(interpreted.message, compiled.message)
    }

    @Test
    fun `a missing document fails alike in both backends`() = inFolder {
        assertFailsAlike(HostDiagnostics.DOCUMENT_NOT_FOUND, "दत्त-लेख + अम् पठँ + लोट् + सिप् ।", "MissingDocument")
    }

    @Test
    fun `a document that cannot be written fails alike in both backends`() = inFolder { folder ->
        File(folder, "दत्त.txt").mkdir()
        assertFailsAlike(HostDiagnostics.DOCUMENT_UNWRITABLE,
            "राम + अम् दत्त-लेख + ङि लिखँ + लोट् + सिप् ।", "UnwritableDocument")
    }

    @Test
    fun `a missing program is a coded failure, not an exception`() = inFolder { folder ->
        val missing = File(folder, "नास्ति.pvm")
        val failure = assertIs<ExecutionResult.Failure>(PaniniVM().evalFile(missing).single())
        assertEquals(HostDiagnostics.PROGRAM_NOT_FOUND, failure.diagnostic?.code)
        val compiled = assertFailsWith<HostException> { BytecodeCompiler.compileFile(missing, "Missing") }
        assertEquals(failure.diagnostic, compiled.diagnostic)
    }

    @Test
    fun `a library that does not parse fails the program and is named`() = inFolder { folder ->
        val main = File(folder, "main.pvm").apply { writeText("दर्शन + टा डुकृञ् + उ + लोट् + सिप् ।") }
        File(folder, "सहाय.pvm").writeText("दर्शन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् । यदि यदि ॥")
        val failure = assertIs<ExecutionResult.Failure>(PaniniVM().evalFile(main).single())
        assertEquals("SYNTAX_ERROR", failure.diagnostic?.code)
        assertTrue(failure.message.startsWith("सहाय.pvm: "), failure.message)
    }

    @Test
    fun `a broken file that the program does not use is not read`() = inFolder { folder ->
        val main = File(folder, "main.pvm").apply { writeText("एक + अम् मुद्र् + णिच् + लोट् + सिप् ।") }
        File(folder, "सहाय.pvm").writeText("दर्शन + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् । यदि यदि ॥")
        assertIs<ExecutionResult.Success>(PaniniVM().evalFile(main).single())
    }

    @Test
    fun `input that does not fit its type is coded`() {
        val failure = compiledInput(listOf("abc"))
        assertEquals(HostDiagnostics.INVALID_INPUT, failure.diagnostic?.code)
        assertEquals(HostDiagnostics.INPUT_ENDED, compiledInput(emptyList()).diagnostic?.code)
        val vm = PaniniVM().apply {
            registerExternalCapability(dev.panini.execution.ExecutionEffect.READ_RESOURCE) { _, _ -> "abc" }
        }
        val interpreted = assertIs<ExecutionResult.Failure>(vm.evalScript(INPUT).last())
        assertEquals(HostDiagnostics.INVALID_INPUT, interpreted.diagnostic?.code)
        assertEquals(interpreted.message, failure.message)
    }

    private fun compiledInput(answers: List<String>) =
        PaniniRuntime.supplyInput(answers) { compiledFailure(INPUT, "InputFailure${answers.size}") }

    private companion object {
        const val INPUT = "निवेश + अम् सङ्ख्या + टा ग्रहँ + श्ना + लोट् + सिप् ।"
    }
}
