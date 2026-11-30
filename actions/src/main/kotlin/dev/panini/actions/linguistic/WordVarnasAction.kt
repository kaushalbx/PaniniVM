package dev.panini.actions.linguistic

import dev.panini.core.Karaka
import dev.panini.execution.DhatuAction
import dev.panini.execution.DhatuOperation
import dev.panini.execution.ExecutionContext
import dev.panini.execution.ExecutionError
import dev.panini.execution.ExecutionExpression
import dev.panini.execution.ExecutionResult
import dev.panini.execution.WordVarnas

/**
 * रामात् वर्णान् गृहाण: the word is the apādāna the varṇas are taken from (1.4.24 ध्रुवमपायेऽपादानम्)
 * and वर्ण, the term of the Śivasūtras and 1.1.69 अणुदित्सवर्णस्य चाप्रत्ययः, is the karman.
 */
object WordVarnasAction : DhatuAction("वर्णविभागः", "शब्दस्य वर्णेषु विभागः") {
    override fun execute(context: ExecutionContext, operation: DhatuOperation): ExecutionResult {
        val karman = context.bindings[Karaka.KARMAN] as? ExecutionExpression.Pada
        if (karman?.prakriti != "वर्ण") return ExecutionResult.Failure(ExecutionError.INVALID_VALUE,
            "अपादानात् ग्रहणे वर्णाः कर्म अपेक्षिताः: शब्दात् वर्णान् गृहाण।")
        val source = context.bindings[Karaka.APADANA]?.let(context::resolveValues)?.singleOrNull()
            ?: return ExecutionResult.Failure(ExecutionError.INVALID_VALUE, "वर्णग्रहणे एकः शब्दः अपादानरूपेण अपेक्षितः।")
        val varnas = try { WordVarnas.of(source) } catch (error: IllegalArgumentException) {
            return ExecutionResult.Failure(ExecutionError.INVALID_VALUE, error.message.orEmpty())
        }
        return ExecutionResult.Success(varnas.toDisplayText(), operation.name,
            listOf("Selected operation ${operation.name}.", "Took ${varnas.items.size} varṇas."), varnas)
    }
}
