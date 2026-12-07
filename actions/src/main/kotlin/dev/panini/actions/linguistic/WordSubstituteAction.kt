package dev.panini.actions.linguistic

import dev.panini.core.Karaka
import dev.panini.execution.DhatuAction
import dev.panini.execution.DhatuOperation
import dev.panini.execution.ExecutionContext
import dev.panini.execution.ExecutionError
import dev.panini.execution.ExecutionResult
import dev.panini.execution.WordVarnas

/**
 * रामायणे य्-वर्णस्य व्-वर्णम् आदिश: आङ् + दिश् puts the accusative ādeśa in place of the genitive sthānin
 * (1.1.49 षष्ठी स्थानेयोगा) wherever it occurs in the locative word, and returns the new word.
 */
object WordSubstituteAction : DhatuAction("शब्दादेशः", "शब्दे स्थानिनः स्थाने आदेशः") {
    override fun execute(context: ExecutionContext, operation: DhatuOperation): ExecutionResult {
        val word = context.bindings[Karaka.ADHIKARANA]?.let(context::resolveValues)?.singleOrNull()
        val sthanin = context.bindings[Karaka.SAMBANDHA]?.let(context::resolveValues)?.singleOrNull()
        val adesha = context.bindings[Karaka.KARMAN]?.let(context::resolveValues)?.singleOrNull()
        if (word == null || sthanin == null || adesha == null) return ExecutionResult.Failure(ExecutionError.INVALID_VALUE,
            "आदेशाय शब्दः सप्तम्या, स्थानी षष्ठ्या, आदेशः द्वितीयया च अपेक्षिताः: रामायणे य्-वर्णस्य व्-वर्णम् आदिश।")
        val result = try { WordVarnas.substitute(word, sthanin, adesha) } catch (error: IllegalArgumentException) {
            return ExecutionResult.Failure(ExecutionError.INVALID_VALUE, error.message.orEmpty())
        }
        return ExecutionResult.Success(result.text, operation.name,
            listOf("Put ${adesha.toDisplayText()} in place of ${sthanin.toDisplayText()} in ${word.toDisplayText()}."), result)
    }
}
