package dev.panini.actions.collection

import dev.panini.core.Karaka
import dev.panini.execution.DhatuAction
import dev.panini.execution.DhatuOperation
import dev.panini.execution.ExecutionContext
import dev.panini.execution.ExecutionError
import dev.panini.execution.ExecutionExpression
import dev.panini.execution.ExecutionResult
import dev.panini.execution.ExpressionShape
import dev.panini.execution.SanskritValue

/**
 * Orders a collection by a binary truth operation in KARANA (1.4.42 साधकतमं करणम्): the operation takes two
 * members and answers whether the first comes before the second. The order is a stable merge sort, so
 * members the operation does not separate keep their written order, and it asks once per comparison.
 */
object ListOrderByAction : DhatuAction("सूचीक्रमणम्", "करणेन सूचीसदस्यानां क्रमः") {
    private class OrderFailure(val result: ExecutionResult.Failure) : RuntimeException(null, null, false, false)

    override fun execute(context: ExecutionContext, operation: DhatuOperation): ExecutionResult {
        val source = context.bindings[Karaka.KARMAN]?.let(context::resolveValues)?.singleOrNull()
            ?: return failure("Ordering requires exactly one list or group in KARMAN.")
        val members = when (source) {
            is SanskritValue.Suchi -> source.items
            is SanskritValue.Gana -> source.elements
            else -> return failure("Ordering cannot use a scalar collection operand.")
        }
        val targetName = context.bindings[Karaka.KARANA]?.let(context::resolve)?.singleOrNull()?.trim()
            ?: return failure("Ordering requires one binary truth operation in KARANA.")
        val target = context.operationCatalog.resolve(targetName, setOf(Karaka.KARMAN), ExpressionShape.COORDINATION)
            ?: orderByKey(members, targetName, source)?.let { return it }
            ?: return ExecutionResult.Failure(ExecutionError.ACTION_FAILED,
                "Ordering operation '$targetName' is not registered as a binary operation.")
        var comparisons = 0

        fun before(first: SanskritValue, second: SanskritValue): Boolean {
            comparisons++
            val inner = ExecutionContext(
                bindings = mapOf(Karaka.KARMAN to ExecutionExpression.Coordination(listOf(
                    ExecutionExpression.Reference("order_first"), ExecutionExpression.Reference("order_second")))),
                selectedOperation = target.name,
                variables = context.variables + mapOf("order_first" to first, "order_second" to second),
                metadata = context.metadata,
                stateStore = context.stateStore,
                externalDispatcher = context.externalDispatcher,
                sutraRegistry = context.sutraRegistry,
                currentGrantha = context.currentGrantha,
                operationCatalog = context.operationCatalog,
                linguisticServices = context.linguisticServices,
                sankhyaRenderer = context.sankhyaRenderer,
            )
            return when (val result = target.action.execute(inner, target)) {
                is ExecutionResult.Success -> ((result.typedValue ?: SanskritValue.of(result.value, target.resultSamjnas))
                    as? SanskritValue.Satya)?.boolean ?: throw OrderFailure(failure(
                    "Ordering operation '$targetName' must produce a typed truth value, comparing " +
                        "'${first.toDisplayText()}' with '${second.toDisplayText()}'."))
                is ExecutionResult.Failure -> throw OrderFailure(ExecutionResult.Failure(result.error,
                    "Ordering failed comparing '${first.toDisplayText()}' with '${second.toDisplayText()}': ${result.message}",
                    result.trace, diagnostic = result.diagnostic))
                else -> throw OrderFailure(ExecutionResult.Failure(ExecutionError.ACTION_FAILED,
                    "Ordering operation '$targetName' returned an unsupported state."))
            }
        }

        fun sort(items: List<SanskritValue>): List<SanskritValue> {
            if (items.size < 2) return items
            val left = sort(items.subList(0, items.size / 2))
            val right = sort(items.subList(items.size / 2, items.size))
            val merged = ArrayList<SanskritValue>(items.size)
            var i = 0
            var j = 0
            while (i < left.size && j < right.size) {
                // The right member moves ahead only when it strictly comes first, which keeps the sort stable.
                if (before(right[j], left[i])) merged += right[j++] else merged += left[i++]
            }
            while (i < left.size) merged += left[i++]
            while (j < right.size) merged += right[j++]
            return merged
        }

        val ordered = try { sort(members) } catch (stop: OrderFailure) { return stop.result }
        val value = SanskritValue.Suchi(ordered, (source as? SanskritValue.Suchi)?.memberType)
        return ExecutionResult.Success(value.toDisplayText(), operation.name,
            listOf("Ordered ${members.size} member(s) by '$targetName' in $comparisons comparison(s)."), value)
    }

    /**
     * मूल्येन अनुक्रमय: when the instrumental names no procedure but a key every member holds, the members (kośas
     * or records) are arranged by their values under it, ascending and stably, as a plain sort orders those values.
     * Null when the members are not kośas or none holds [key], so the instrumental is reported as an unknown procedure.
     */
    private fun orderByKey(members: List<SanskritValue>, key: String, source: SanskritValue): ExecutionResult? {
        val kosas = members.map { it as? SanskritValue.Rupa ?: return null }
        val keyValue = SanskritValue.Shabda(key)
        if (kosas.isEmpty() || kosas.none { dev.panini.execution.Kosha.hasKey(it, keyValue) }) return null
        kosas.firstOrNull { !dev.panini.execution.Kosha.hasKey(it, keyValue) }?.let { lacking ->
            return failure("Ordering by '$key' requires every member to hold that key; ${lacking.toDisplayText()} does not.")
        }
        val values = kosas.map { dev.panini.execution.Kosha.lookup(it, keyValue) }
        val sort = ListSortAction.Ascending
        if (values.any { it.javaClass != values.first().javaClass || sort.orderKey(it) == null }) return failure(
            "Ordering by '$key' requires its values to be of one comparable kind (number, ordinal, rational, text, or truth).")
        val ordered = kosas.indices.sortedWith { left, right -> sort.compareTyped(values[left], values[right]) }.map { members[it] }
        val value = SanskritValue.Suchi(ordered, (source as? SanskritValue.Suchi)?.memberType)
        return ExecutionResult.Success(value.toDisplayText(), "सूचीक्रमणम्",
            listOf("Ordered ${members.size} member(s) by their values under '$key'."), value)
    }

    private fun failure(message: String) = ExecutionResult.Failure(ExecutionError.INVALID_VALUE, message)
}
