package dev.panini.compiler

import dev.panini.execution.*
import kotlin.test.*

class ProcedureArgumentMorphologyParityTest {
    @Test fun `both backends reject plural procedure and scope references rather than execute once`() {
        val calls = listOf("परीक्षण + भ्याम्", "परीक्षण + भिस्",
            "परीक्षण + टा गणित + ओस्", "परीक्षण + टा गणित + आम्")
        for ((index, call) in calls.withIndex()) {
            val source = """
                परीक्षण + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
                मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।
                मान + अम् एक + अम् च युज् + णिच् + लोट् + सिप् ॥
                पञ्चन् + शस् $call डुकृञ् + उ + लोट् + सिप् ।
            """.trimIndent()
            val results = PaniniVM().evalScript(source)
            val failure = assertIs<ExecutionResult.Failure>(results.last(), "$call: $results")
            assertTrue(failure.message.startsWith("INVALID_PROCEDURE_NUMBER:"), failure.message)
            assertContains(failure.message, "at offsets")
            val diagnostic = assertNotNull(failure.diagnostic)
            assertEquals("INVALID_PROCEDURE_NUMBER", diagnostic.code)
            assertNotNull(diagnostic.span)
            assertTrue(diagnostic.offendingText.isNotEmpty())
            assertFails(call) { BytecodeCompiler.compileAndLoad(source, "InvalidProcedureNumber$index") }
        }
    }

    @Test fun `unsupported procedure operand cases are not silently dropped by either backend`() {
        for ((index, ending) in listOf("सुँ", "टा", "ङे", "ङसिँ").withIndex()) {
            val source = """
                परीक्षण + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।
                मान + सुँ सङ्ख्या + सुँ असँ + लट् + तिप् ।
                मान + अम् एक + अम् च युज् + णिच् + लोट् + सिप् ॥
                राम + $ending पञ्चन् + शस् परीक्षण + टा डुकृञ् + उ + लोट् + सिप् ।
            """.trimIndent()
            val interpreted = PaniniVM().evalScript(source)
            val interpretedFailure = assertIs<ExecutionResult.Failure>(interpreted.last(), "$ending: $interpreted")
            assertEquals("UNSUPPORTED_ARGUMENT_MORPHOLOGY",
                assertNotNull(interpretedFailure.diagnostic).code)
            val validation = PrakriyaScriptValidator.validate(source)
                .first { it.code == "UNSUPPORTED_ARGUMENT_MORPHOLOGY" }
            assertTrue(validation.length > 0)
            assertTrue(validation.offendingText.startsWith("राम+$ending"), validation.offendingText)
            val compiled = assertFailsWith<CompilerUnsupportedException>(
                "$ending must not compile as if राम were absent") {
                BytecodeCompiler.compileAndLoad(source, "InvalidProcedureOperand$index")
            }
            val diagnostic = assertNotNull(compiled.diagnostic)
            assertEquals("UNSUPPORTED_ARGUMENT_MORPHOLOGY", diagnostic.code)
            assertTrue(diagnostic.offendingText.startsWith("राम+$ending"), diagnostic.offendingText)
            assertNotNull(diagnostic.span)
        }
    }
}
