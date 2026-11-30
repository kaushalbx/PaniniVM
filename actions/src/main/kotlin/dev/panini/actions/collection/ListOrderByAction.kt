package dev.panini.actions.collection

import dev.panini.core.Karaka
import dev.panini.execution.DhatuAction
import dev.panini.execution.DhatuOperation
import dev.panini.execution.ExecutionContext
import dev.panini.execution.ExecutionError
import dev.panini.execution.ExecutionExpression
import dev.panini.execution.ExecutionResult
import dev.panini.execution.ExpressionShape
import dev.panini.execution.Kosha
import dev.panini.execution.SanskritValue

/**
 * Orders a collection by what KARANA names (1.4.42 साधकतमं करणम्): either a binary truth operation, which takes
 * two members and answers whether the first comes before the second, or one or more keys every member holds.
 * अनु + क्रमुँ + णिच् arranges in that order and प्रति + क्रमुँ + णिच् in the reverse order. The order is stable either
 * way: members the operation or keys do not separate keep their written order.
 */
sealed class ListOrderByAction(name: String, private val descending: Boolean) :
    DhatuAction(name, if (descending) "करणेन सूचीसदस्यानां प्रतिक्रमः" else "करणेन सूचीसदस्यानां क्रमः") {

    /** अनुक्रमय: in the order the operation or keys give. */
    object Ascending : ListOrderByAction("सूचीक्रमणम्", false)

    /** प्रतिक्रमय: in the reverse of that order. */
    object Descending : ListOrderByAction("सूचीप्रतिक्रमणम्", true)

    private class OrderFailure(val result: ExecutionResult.Failure) : RuntimeException(null, null, false, false)

    override fun execute(context: ExecutionContext, operation: DhatuOperation): ExecutionResult {
        val source = context.bindings[Karaka.KARMAN]?.let(context::resolveValues)?.singleOrNull()
            ?: return failure("Ordering requires exactly one list or group in KARMAN.")
        val members = when (source) {
            is SanskritValue.Suchi -> source.items
            is SanskritValue.Gana -> source.elements
            else -> return failure("Ordering cannot use a scalar collection operand.")
        }
        val names = context.bindings[Karaka.KARANA]?.let(context::resolve)?.map(String::trim)
            ?.takeIf { it.isNotEmpty() }
            ?: return failure("Ordering requires one binary truth operation, or keys, in KARANA.")
        // मूल्येन नाम्ना च: coordinated instrumentals are keys in order, the later ones breaking ties.
        if (names.size > 1) return orderByKeys(members, names, source)
            ?: failure("Ordering by '${names.joinToString()}' requires kośa members holding those keys.")
        val targetName = names.single()
        val target = context.operationCatalog.resolve(targetName, setOf(Karaka.KARMAN), ExpressionShape.COORDINATION)
            ?: orderByKeys(members, names, source)?.let { return it }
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

        // In the reverse order a member comes first when the operation puts it after the other.
        fun precedes(first: SanskritValue, second: SanskritValue): Boolean =
            if (descending) before(second, first) else before(first, second)

        fun sort(items: List<SanskritValue>): List<SanskritValue> {
            if (items.size < 2) return items
            val left = sort(items.subList(0, items.size / 2))
            val right = sort(items.subList(items.size / 2, items.size))
            val merged = ArrayList<SanskritValue>(items.size)
            var i = 0
            var j = 0
            while (i < left.size && j < right.size) {
                // The right member moves ahead only when it strictly comes first, which keeps the sort stable.
                if (precedes(right[j], left[i])) merged += right[j++] else merged += left[i++]
            }
            while (i < left.size) merged += left[i++]
            while (j < right.size) merged += right[j++]
            return merged
        }

        val ordered = try { sort(members) } catch (stop: OrderFailure) { return stop.result }
        val value = SanskritValue.Suchi(ordered, (source as? SanskritValue.Suchi)?.memberType)
        return ExecutionResult.Success(value.toDisplayText(), operation.name,
            listOf("Ordered ${members.size} member(s) by '$targetName'${if (descending) " in reverse" else ""} " +
                "in $comparisons comparison(s)."), value)
    }

    /**
     * मूल्येन (नाम्ना च) अनुक्रमय: when the instrumentals name no procedure but keys the members hold, the members
     * (kośas or records) are arranged by their values under the first key, ties broken by the next, as a plain
     * sort orders those values. Null when the members are not kośas or none holds the first key, so a single
     * instrumental is then reported as an unknown procedure.
     */
    private fun orderByKeys(members: List<SanskritValue>, keys: List<String>, source: SanskritValue): ExecutionResult? {
        val kosas = members.map { it as? SanskritValue.Rupa ?: return null }
        val keyValues = keys.map(SanskritValue::Shabda)
        if (kosas.isEmpty() || kosas.none { Kosha.hasKey(it, keyValues.first()) }) return null
        val sort = ListSortAction.Ascending
        val columns = keyValues.map { keyValue ->
            kosas.firstOrNull { !Kosha.hasKey(it, keyValue) }?.let { lacking ->
                return failure("Ordering by '${keyValue.text}' requires every member to hold that key; " +
                    "${lacking.toDisplayText()} does not.")
            }
            val values = kosas.map { Kosha.lookup(it, keyValue) }
            if (values.any { it.javaClass != values.first().javaClass || sort.orderKey(it) == null }) return failure(
                "Ordering by '${keyValue.text}' requires its values to be of one comparable kind " +
                    "(number, ordinal, rational, text, or truth).")
            values
        }
        val byKeys = Comparator<Int> { left, right ->
            columns.asSequence().map { sort.compareTyped(it[left], it[right]) }.firstOrNull { it != 0 } ?: 0
        }
        // sortedWith is stable, so members equal under every key keep their written order in both directions.
        val ordered = kosas.indices.sortedWith(if (descending) byKeys.reversed() else byKeys).map { members[it] }
        val value = SanskritValue.Suchi(ordered, (source as? SanskritValue.Suchi)?.memberType)
        return ExecutionResult.Success(value.toDisplayText(), name,
            listOf("Ordered ${members.size} member(s) by their values under '${keys.joinToString()}'" +
                "${if (descending) " in reverse" else ""}."), value)
    }

    private fun failure(message: String) = ExecutionResult.Failure(ExecutionError.INVALID_VALUE, message)
}
