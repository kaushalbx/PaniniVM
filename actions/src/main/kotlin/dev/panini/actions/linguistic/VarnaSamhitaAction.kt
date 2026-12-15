package dev.panini.actions.linguistic

import dev.panini.core.Karaka
import dev.panini.execution.DhatuAction
import dev.panini.execution.DhatuOperation
import dev.panini.execution.ExecutionContext
import dev.panini.execution.ExecutionError
import dev.panini.execution.ExecutionResult
import dev.panini.execution.WordVarnas

/** पङ्क्तिं सन्धेहि: a list of varṇas joined in saṃhitā (1.4.109) is one word; a list of words is joined by sandhi. */
object VarnaSamhitaAction : DhatuAction("वर्णसंहिता", "वर्णानां संहितया शब्दः") {
    override fun execute(context: ExecutionContext, operation: DhatuOperation): ExecutionResult {
        val source = context.bindings[Karaka.KARMAN]?.let(context::resolveValues)?.singleOrNull()
            ?: return ExecutionResult.Failure(ExecutionError.INVALID_VALUE, "संहितायै वर्णानाम् एका सूची कर्मरूपेण अपेक्षिता।")
        val word = try { WordVarnas.join(source, context.linguisticServices.joinSandhi) } catch (error: IllegalArgumentException) {
            return ExecutionResult.Failure(ExecutionError.INVALID_VALUE, error.message.orEmpty())
        }
        return ExecutionResult.Success(word.text, operation.name,
            listOf("Selected operation ${operation.name}.", "Joined the members into ${word.text}."), word)
    }
}
