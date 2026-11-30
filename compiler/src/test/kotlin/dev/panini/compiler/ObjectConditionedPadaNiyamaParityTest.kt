package dev.panini.compiler

import dev.panini.execution.ExecutionResult
import dev.panini.execution.PaniniVM
import kotlin.test.Test
import kotlin.test.assertIs
import kotlin.test.assertTrue

/** The clause-level pada niyamas (1.3.25–29, 1.3.84) refuse the same sentences when compiled as when interpreted. */
class ObjectConditionedPadaNiyamaParityTest {
    private fun Throwable.chain() = generateSequence(this) { it.cause }.joinToString(" | ") { it.message.orEmpty() }

    private fun refusedByBoth(source: String, sutra: String, name: String) {
        val interpreted = assertIs<ExecutionResult.Failure>(PaniniVM().evalScript(source).last(), source)
        assertTrue(sutra in interpreted.toString(), "interpreter: $interpreted")
        val compiled = runCatching { BytecodeCompiler.compile(source, name) }.exceptionOrNull()
        assertTrue(compiled != null && sutra in compiled.chain(), "compiler: ${compiled?.chain()}")
    }

    @Test fun `upa ram with an object refuses atmanepada in both backends`() =
        refusedByBoth("राम + सुँ सीता + अम् उप + रमुँ + लट् + त ।", "1.3.84", "UpaRamAtmanepada")

    @Test fun `sam gam without an object refuses parasmaipada in both backends`() =
        refusedByBoth("राम + सुँ सम् + गमॢँ + लट् + तिप् ।", "1.3.29", "SamGamParasmaipada")

    @Test fun `aa yam without an object refuses parasmaipada in both backends`() =
        refusedByBoth("राम + सुँ आङ् + यमँ + लट् + तिप् ।", "1.3.28", "AaYamParasmaipada")
}
