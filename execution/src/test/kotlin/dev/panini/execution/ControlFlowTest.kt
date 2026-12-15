package dev.panini.execution

import kotlin.test.Test
import kotlin.test.assertEquals
import kotlin.test.assertIs
import kotlin.test.assertTrue

class ControlFlowTest {
    private val send = "वार्ता + अम् प्रेष् + णिच् + लोट् + सिप् ।"
    private val show = { number: String -> "$number + अम् मुद्र् + णिच् + लोट् + सिप्" }
    private val declaration = "प्रेषण + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\n" +
        "${show("एक")} ।\nवार्ता + अम् प्रेष् + णिच् + लोट् + सिप् ।\n${show("एक")} ॥\n"

    private fun run(source: String, allow: Boolean?): Pair<List<ExecutionResult>, Int> {
        val vm = PaniniVM()
        var asked = 0
        val ask: ((ExecutionResult) -> ExecutionScope?)? = allow?.let { yes ->
            { result ->
                asked++
                if (yes) ExecutionScope(capabilities = (result as ExecutionResult.NeedsApproval).requiredEffects) else null
            }
        }
        return vm.evalScript(source, sessionKey = "control-flow",
            scope = vm.defaultScope.copy(requestAuthority = ask)) to asked
    }

    private fun printed(results: List<ExecutionResult>) = results.filterIsInstance<ExecutionResult.Success>()
        .filter { it.outputKind == OutputKind.CONSOLE }.map { it.value }

    @Test
    fun `a procedure goes on after its action is permitted, and so does its caller`() {
        val (results, asked) = run(declaration + "प्रेषण + टा डुकृञ् + उ + लोट् + सिप् ।\n${show("एक")} ।", allow = true)
        assertTrue(results.none { it !is ExecutionResult.Success }, "$results")
        assertEquals(3, printed(results).size, "$results")
        assertEquals(1, asked)
    }

    @Test
    fun `a procedure called by a procedure goes on`() {
        val outer = "कार्य + सुँ नाम प्रक्रिया + सुँ असँ + लट् + तिप् ।\nप्रेषण + टा डुकृञ् + उ + लोट् + सिप् ।\n${show("एक")} ॥\n"
        val (results, _) = run(declaration + outer + "कार्य + टा डुकृञ् + उ + लोट् + सिप् ।\n${show("एक")} ।", allow = true)
        assertEquals(4, printed(results).size, "$results")
    }

    @Test
    fun `a refusal fails where it stands`() {
        val (refused, _) = run("$send\n${show("एक")} ।", allow = false)
        assertIs<ExecutionResult.Failure>(refused.last())
        assertTrue(printed(refused).isEmpty())
    }

    @Test
    fun `a host that does not answer gets the suspension`() {
        val (results, _) = run(declaration + "प्रेषण + टा डुकृञ् + उ + लोट् + सिप् ।\n${show("एक")} ।", allow = null)
        assertIs<ExecutionResult.NeedsApproval>(results.last())
        assertEquals(1, printed(results).size)
    }

    @Test
    fun `विरम in a यावत् loop ends the script`() {
        val (results, _) = run("त्रि + कृत्वसुच् यावत् एक + सुँ एक + टा सम + सुँ असँ + लट् + तिप् तावत् " +
            "${show("एक").replace("लोट् + सिप्", "क्त्वा")} वि + रमुँ + लोट् + सिप् ।\n${show("एक")} ।", allow = null)
        assertEquals(1, printed(results).size, "$results")
    }
}
