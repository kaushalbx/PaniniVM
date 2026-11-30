package dev.panini.actions.linguistic

import dev.panini.core.Karaka
import dev.panini.execution.DhatuAction
import dev.panini.execution.DhatuOperation
import dev.panini.execution.ExecutionContext
import dev.panini.execution.ExecutionError
import dev.panini.execution.ExecutionResult
import dev.panini.execution.WordVarnas

/**
 * रामायणं य्-वर्णे विभज: वि + भज् divides the word (karman) at the varṇas named in the locative, or at the ordinal
 * place where its second part begins (रामायणं तृतीये विभज: [रा, मायण]), the place of
 * the division (1.4.45 आधारोऽधिकरणम्), and returns the parts as a list of words.
 */
object WordSplitAction : DhatuAction("शब्दविभागः", "वर्णे शब्दस्य विभागः") {
    override fun execute(context: ExecutionContext, operation: DhatuOperation): ExecutionResult {
        val word = context.bindings[Karaka.KARMAN]?.let(context::resolveValues)?.singleOrNull()
            ?: return ExecutionResult.Failure(ExecutionError.INVALID_VALUE, "विभागाय एकः शब्दः कर्मरूपेण अपेक्षितः।")
        val at = context.bindings[Karaka.ADHIKARANA]?.let(context::resolveValues)?.singleOrNull()
            ?: return ExecutionResult.Failure(ExecutionError.INVALID_VALUE, "विभागस्थानम् एकः वर्णः पूरणसङ्ख्या वा अधिकरणरूपेण अपेक्षिता।")
        val parts = try { WordVarnas.split(word, at) } catch (error: IllegalArgumentException) {
            return ExecutionResult.Failure(ExecutionError.INVALID_VALUE, error.message.orEmpty())
        }
        return ExecutionResult.Success(parts.toDisplayText(), operation.name,
            listOf("Selected operation ${operation.name}.",
                "Divided ${word.toDisplayText()} at ${at.toDisplayText()} into ${parts.items.size} part(s)."), parts)
    }
}
