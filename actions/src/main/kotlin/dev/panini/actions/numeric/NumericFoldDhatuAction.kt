package dev.panini.actions.numeric

import dev.panini.actions.missingKaraka
import dev.panini.actions.sutra.BlueprintDhatuAction
import dev.panini.core.Karaka
import dev.panini.execution.DhatuOperation
import dev.panini.execution.ExecutionContext
import dev.panini.execution.ExecutionError
import dev.panini.execution.ExecutionResult
import dev.panini.execution.SanskritValue
import dev.panini.execution.numericOverflow
import dev.panini.execution.renderSankhyaResult
import dev.panini.execution.resolveSankhyaValues
import dev.panini.sutra.SutraRole
import dev.panini.sutra.runtime.SutraArtha
import dev.panini.sutra.runtime.SutraArthaValue
import dev.panini.sutra.runtime.SutraBlueprint
import dev.panini.sutra.runtime.SutraId
import dev.panini.sutra.runtime.SutraSource

enum class NumericFoldOperator(
    val symbol: String,
    val identity: Long?,
) {
    ADD("+", 0L),
    SUBTRACT("-", null),
    MULTIPLY("*", 1L),
    DIVIDE("/", null),
    MODULO("%", null),
}

/**
 * Shared interpreter for declarative numeric-fold action sūtras.
 */
abstract class NumericFoldDhatuAction(
    id: String,
    source: String,
    name: String,
    description: String,
    val operator: NumericFoldOperator,
    val minimumOperands: Int,
) : BlueprintDhatuAction(
    name = name,
    description = description,
    blueprint = SutraBlueprint(
        id = SutraId(id),
        source = SutraSource.Program(
            grantha = "dhatu-actions.numeric",
            location = id,
            text = source,
        ),
        role = SutraRole.Vidhi,
        artha = SutraArtha(
            kind = "dhatu-action",
            fields = mapOf(
                "action" to SutraArthaValue.Symbol("numeric-fold"),
                "operator" to SutraArthaValue.Symbol(operator.name),
                "operandKaraka" to SutraArthaValue.Symbol(Karaka.KARMAN.name),
                "minimumOperands" to SutraArthaValue.Number(minimumOperands.toLong()),
                "overflow" to SutraArthaValue.Symbol("reject"),
                "result" to SutraArthaValue.Symbol("sankhya"),
            ),
        ),
    ),
) {
    final override fun executeBlueprint(
        context: ExecutionContext,
        operation: DhatuOperation,
    ): ExecutionResult {
        val fields = blueprint.artha.fields
        val operandKaraka = (fields["operandKaraka"] as SutraArthaValue.Symbol).name
            .let(Karaka::valueOf)
        val expression = context.bindings[operandKaraka]
            ?: return missingKaraka(operation, operandKaraka)
        val operands = context.resolve(expression)
        val memberFrame = dev.panini.execution.NaturalOperationResolver.resolve(operation, context)
            as? dev.panini.execution.NaturalOperation.CollectionSummation
        // With a fraction or a number past the ordinary range every step is exact; whole numbers divide as whole numbers do.
        if (memberFrame == null) context.resolveValues(expression).takeIf { values -> values.any { it !is SanskritValue.Sankhya } &&
            values.all { dev.panini.execution.Fractions.parts(it) != null } }?.let { return exactly(it, operation) }
        val values = if (memberFrame != null) {
            val collection = context.resolveValues(memberFrame.collection).singleOrNull().let { (it as? SanskritValue.Range)?.let{ r -> dev.panini.execution.membersOf(r) } ?: it as? SanskritValue.Suchi }
                ?: return ExecutionResult.Failure(ExecutionError.INVALID_VALUE, "Member summation requires one list as its genitive whole.")
            if (collection.items.any { it is SanskritValue.Rational || it is SanskritValue.MahaSankhya }) {
                val result = dev.panini.execution.sumNumericCollection(collection) { context.renderSankhyaResult(it) }
                    ?: return ExecutionResult.Failure(ExecutionError.INVALID_VALUE,
                        "Member summation requires valid numeric members and a representable result.")
                return ExecutionResult.Success(result.toDisplayText(), operation.name,
                    listOf("Selected action sūtra ${blueprint.id}.", "Summed immediate numeric members exactly."), result)
            }
            dev.panini.execution.numericCollectionMembers(collection)
                ?: return ExecutionResult.Failure(ExecutionError.INVALID_VALUE, "Number-member summation requires numeric members.")
        } else context.resolveSankhyaValues(expression)
        if (values == null) return ExecutionResult.Failure(
            ExecutionError.INVALID_VALUE,
            "The operand is not an annotated saṅkhyā value.",
            listOf("Selected action sūtra ${blueprint.id}."),
        )
        val minimumOperands = (fields["minimumOperands"] as SutraArthaValue.Number).value.toInt()
        if (values.size < minimumOperands && memberFrame == null) {
            return ExecutionResult.Failure(
                ExecutionError.INVALID_VALUE,
                "$name requires at least $minimumOperands number operands.",
                listOf("Selected action sūtra ${blueprint.id}."),
            )
        }
        val operator = NumericFoldOperator.valueOf(
            (fields["operator"] as SutraArthaValue.Symbol).name,
        )
        val resultValue = runCatching {
            when (operator) {
                NumericFoldOperator.ADD -> values.fold(requireNotNull(operator.identity), Math::addExact)
                NumericFoldOperator.SUBTRACT ->
                    values.drop(1).fold(values.first(), Math::subtractExact)
                NumericFoldOperator.MULTIPLY ->
                    values.fold(requireNotNull(operator.identity), Math::multiplyExact)
                NumericFoldOperator.DIVIDE -> {
                    if (values.drop(1).any { it == 0L }) {
                        return ExecutionResult.Failure(
                            ExecutionError.INVALID_VALUE,
                            "Division by zero (शून्य) is undefined.",
                            listOf("Selected action sūtra ${blueprint.id}."),
                        )
                    }
                    values.drop(1).fold(values.first()) { acc, v -> acc / v }
                }
                NumericFoldOperator.MODULO -> {
                    if (values.drop(1).any { it == 0L }) {
                        return ExecutionResult.Failure(
                            ExecutionError.INVALID_VALUE,
                            "Modulo by zero (शून्य) is undefined.",
                            listOf("Selected action sūtra ${blueprint.id}."),
                        )
                    }
                    values.drop(1).fold(values.first()) { acc, v -> acc % v }
                }
            }
        }.getOrElse {
            // Past the ordinary range the same work is done with numbers of any size.
            val written = context.resolveValues(expression)
            return exactly(if (memberFrame != null) written.flatMap { dev.panini.execution.membersOf(it)?.items.orEmpty() } else written, operation)
        }
        val result = context.renderSankhyaResult(resultValue) ?: return ExecutionResult.Failure(
            ExecutionError.INVALID_VALUE,
            "The result $resultValue is outside the supported Sanskrit number vocabulary.",
            listOf("Resolved ${operands.joinToString(" ${operator.symbol} ")}."),
        )
        return ExecutionResult.Success(
            result,
            operation.name,
            listOf(
                "Selected action sūtra ${blueprint.id}.",
                "Resolved ${operands.joinToString(" ${operator.symbol} ")}.",
                "Produced $result.",
            ),
            SanskritValue.Sankhya(resultValue, result),
        )
    }

    private fun exactly(values: List<SanskritValue>, operation: DhatuOperation): ExecutionResult {
        val numbers = dev.panini.execution.Fractions
        fun failure(message: String) = ExecutionResult.Failure(ExecutionError.INVALID_VALUE, message, listOf("Selected action sūtra ${blueprint.id}."))
        val operator = NumericFoldOperator.valueOf((blueprint.artha.fields["operator"] as SutraArthaValue.Symbol).name)
        val whole = values.all { numbers.wholeOf(it) != null }
        if (operator == NumericFoldOperator.MODULO && !whole) return failure("शेषः पूर्णसङ्ख्यानाम् एव। (A remainder is of whole numbers.)")
        val divides = operator == NumericFoldOperator.DIVIDE || operator == NumericFoldOperator.MODULO
        if (divides && values.drop(1).any { numbers.parts(it)?.first?.signum() == 0 })
            return failure(if (operator == NumericFoldOperator.MODULO) "Modulo by zero (शून्य) is undefined." else "Division by zero (शून्य) is undefined.")
        val result = values.drop(1).fold(values.first()) { acc, value -> when (operator) {
            NumericFoldOperator.ADD -> numbers.combine(dev.panini.execution.Fractions.Operation.ADD, acc, value)
            NumericFoldOperator.SUBTRACT -> numbers.combine(dev.panini.execution.Fractions.Operation.SUBTRACT, acc, value)
            NumericFoldOperator.MULTIPLY -> numbers.combine(dev.panini.execution.Fractions.Operation.MULTIPLY, acc, value)
            NumericFoldOperator.MODULO -> numbers.divide(acc, value, remainder = true)
            NumericFoldOperator.DIVIDE -> if (whole) numbers.divide(acc, value, remainder = false)
                else numbers.combine(dev.panini.execution.Fractions.Operation.DIVIDE, acc, value)
        } ?: return numericOverflow(operation) }
        return ExecutionResult.Success(result.toDisplayText(), operation.name, listOf("Selected action sūtra ${blueprint.id}.", "Combined exactly."), result)
    }
}
