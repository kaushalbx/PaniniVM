package dev.panini.actions.linguistic

import dev.panini.core.Karaka
import dev.panini.execution.CopularPredicate
import dev.panini.execution.DhatuAction
import dev.panini.execution.DhatuOperation
import dev.panini.execution.ExecutionContext
import dev.panini.execution.ExecutionError
import dev.panini.execution.ExecutionResult
import dev.panini.execution.SanskritValue
import dev.panini.execution.WordVarnas

/**
 * रामायणस्य आदिः रामः अस्ति, रामायणस्य अन्तः अयनम् अस्ति: the nominative subject is the beginning
 * (आदि) or the end (अन्त) of the genitive word. Both are compared as varṇas, so रा is not the
 * beginning of रम, and राम् is the beginning of रामायण while राम is not.
 */
object WordBoundaryAction : DhatuAction("शब्दसीमा", "शब्दस्य आदेः अन्तस्य वा परीक्षणम्") {
    override fun execute(context: ExecutionContext, operation: DhatuOperation): ExecutionResult {
        val predicate = context.copularPredicate
        if (predicate != CopularPredicate.BEGINS && predicate != CopularPredicate.ENDS) return ExecutionResult.Failure(
            ExecutionError.INVALID_VALUE, "A word boundary needs the predicate आदि or अन्त.")
        val part = context.bindings[Karaka.KARTR]?.let(context::resolveValues)?.singleOrNull()
        val whole = context.bindings[Karaka.SAMBANDHA]?.let(context::resolveValues)?.singleOrNull()
        if (part == null || whole == null) return ExecutionResult.Failure(ExecutionError.INVALID_VALUE,
            "आदि and अन्त need one nominative part and one genitive word: रामायणस्य आदिः रामः अस्ति।")
        val (partVarnas, wholeVarnas) = try {
            WordVarnas.of(part).items to WordVarnas.of(whole).items
        } catch (error: IllegalArgumentException) {
            return ExecutionResult.Failure(ExecutionError.INVALID_VALUE, error.message.orEmpty())
        }
        val holds = partVarnas.isNotEmpty() && partVarnas.size <= wholeVarnas.size &&
            (if (predicate == CopularPredicate.BEGINS) wholeVarnas.take(partVarnas.size) else wholeVarnas.takeLast(partVarnas.size))
                .map { it.toDisplayText() } == partVarnas.map { it.toDisplayText() }
        val name = if (predicate == CopularPredicate.BEGINS) "beginning" else "end"
        return ExecutionResult.Success(if (holds) "सत्यम्" else "असत्यम्", operation.name,
            listOf("Compared ${part.toDisplayText()} with the $name of ${whole.toDisplayText()} by varṇas."),
            typedValue = SanskritValue.Satya(holds), conditionValue = holds)
    }
}
