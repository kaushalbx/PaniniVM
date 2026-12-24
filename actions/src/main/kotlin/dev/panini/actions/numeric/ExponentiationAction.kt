package dev.panini.actions.numeric

import dev.panini.core.Karaka
import dev.panini.execution.DhatuAction
import dev.panini.execution.DhatuOperation
import dev.panini.execution.ExecutionContext
import dev.panini.execution.ExecutionError
import dev.panini.execution.ExecutionResult
import dev.panini.execution.Fractions
import dev.panini.execution.SanskritValue
import dev.panini.execution.numericOverflow
import dev.panini.execution.renderSankhyaResult
import dev.panini.execution.resolveSankhyaValues

/** Exponentiation (power / ghāta) over Sanskrit number words. */
object ExponentiationAction : DhatuAction("सङ्ख्याघातः", "सङ्ख्यायाः घातवर्धनम्") {
    override fun execute(context: ExecutionContext, operation: DhatuOperation): ExecutionResult {
        val expression = context.bindings[Karaka.KARMAN]
            ?: return dev.panini.actions.missingKaraka(operation, Karaka.KARMAN)
        val operands = context.resolve(expression)
        val written = context.resolveValues(expression)
        if (written.any { it is SanskritValue.MahaSankhya } && written.size >= 2) {
            val exponent = (written[1] as? SanskritValue.Sankhya)?.value?.takeIf { it in 0..Int.MAX_VALUE.toLong() } ?: return numericOverflow(operation)
            val power = Fractions.power(written[0], exponent) ?: return numericOverflow(operation)
            return ExecutionResult.Success(power.toDisplayText(), operation.name, listOf("Selected operation ${operation.name}."), power)
        }
        val values = context.resolveSankhyaValues(expression) ?: return ExecutionResult.Failure(
            ExecutionError.INVALID_VALUE, "The operand is not an annotated saṅkhyā value."
        )
        if (values.size < 2) {
            return ExecutionResult.Failure(
                ExecutionError.INVALID_VALUE,
                "Exponentiation requires at least 2 number operands (base and exponent).",
                listOf("Selected operation ${operation.name}."),
            )
        }
        val base = values[0]
        val exp = values[1]
        if (exp < 0 || exp > Int.MAX_VALUE) {
            return ExecutionResult.Failure(ExecutionError.INVALID_VALUE, "Exponent $exp is unsupported.")
        }
        val power = Fractions.power(written[0], exp) ?: return numericOverflow(operation)
        if (power is SanskritValue.MahaSankhya) return ExecutionResult.Success(power.toDisplayText(), operation.name,
            listOf("Selected operation ${operation.name}."), power)
        val pow = (power as SanskritValue.Sankhya).value
        val result = context.renderSankhyaResult(pow) ?: return ExecutionResult.Failure(
            ExecutionError.INVALID_VALUE,
            "The result $pow ($base^$exp) is outside the supported Sanskrit number vocabulary.",
            listOf("Resolved $base ^ $exp.")
        )
        return ExecutionResult.Success(
            result,
            operation.name,
            listOf(
                "Selected operation ${operation.name}.",
                "Resolved $base ^ $exp.",
                "Produced $result.",
            ),
            SanskritValue.Sankhya(pow, result),
        )
    }
}
