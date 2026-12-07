package dev.panini.actions.linguistic

import dev.panini.core.Karaka
import dev.panini.execution.DhatuAction
import dev.panini.execution.DhatuOperation
import dev.panini.execution.ExecutionContext
import dev.panini.execution.ExecutionError
import dev.panini.execution.ExecutionResult
import dev.panini.execution.SanskritValue
import dev.panini.execution.WordVarnas

/**
 * यण् रामायणे अस्ति: the nominative part occurs somewhere in the locative word, its place (1.4.45
 * आधारोऽधिकरणम्). Both are compared as varṇas, like आदि and अन्त, so राम् is in रामायण but राम is not.
 */
object WordContainsAction : DhatuAction("शब्दान्तर्गतिः", "शब्दे अंशस्य अस्तित्व-परीक्षणम्") {
    override fun execute(context: ExecutionContext, operation: DhatuOperation): ExecutionResult {
        val part = context.bindings[Karaka.KARTR]?.let(context::resolveValues)?.singleOrNull()
        val whole = context.bindings[Karaka.ADHIKARANA]?.let(context::resolveValues)?.singleOrNull()
        if (part == null || whole == null) return ExecutionResult.Failure(ExecutionError.INVALID_VALUE,
            "अंशः प्रथमया शब्दः सप्तम्या च अपेक्षितौ: यण् रामायणे अस्ति।")
        val holds = try { WordVarnas.contains(whole, part) } catch (error: IllegalArgumentException) {
            return ExecutionResult.Failure(ExecutionError.INVALID_VALUE, error.message.orEmpty())
        }
        return ExecutionResult.Success(if (holds) "सत्यम्" else "असत्यम्", operation.name,
            listOf("Looked for ${part.toDisplayText()} in ${whole.toDisplayText()} by varṇas."),
            typedValue = SanskritValue.Satya(holds), conditionValue = holds)
    }
}
