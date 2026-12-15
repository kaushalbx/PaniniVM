package dev.panini.actions.collection

import dev.panini.core.Karaka
import dev.panini.execution.DhatuAction
import dev.panini.execution.DhatuOperation
import dev.panini.execution.ExecutionContext
import dev.panini.execution.ExecutionError
import dev.panini.execution.ExecutionResult
import dev.panini.execution.NominalOperandRole
import dev.panini.execution.SanskritValue

/**
 * A list divided into a list of lists, members kept in order:
 *
 * - [Parts], `त्रि + धा` (5.3.42 संख्याया विधार्थे धा, त्रिधा विभज): into that many parts, as equal as they can be, the
 *   longer parts first. More parts than members is an error, never an empty part.
 * - [Groups], `द्वि + शस् + सुँ` (5.4.43 संख्यैकवचनाच्च वीप्सायाम्, द्विशः विभज): that many members at a time; the last
 *   group holds what is left.
 */
sealed class ListPortionAction(name: String, description: String, private val role: NominalOperandRole) :
    DhatuAction(name, description) {

    object Parts : ListPortionAction("सूचीविधाविभागः", "सूच्याः तावद्भागेषु विभागः (त्रिधा)", NominalOperandRole.PARTS)
    object Groups : ListPortionAction("सूचीशोविभागः", "सूच्याः तावत्सदस्यसमूहेषु विभागः (द्विशः)", NominalOperandRole.GROUP_SIZE)

    override fun execute(context: ExecutionContext, operation: DhatuOperation): ExecutionResult {
        val list = context.bindings[Karaka.KARMAN]?.let { context.resolveValues(it).singleOrNull() }
        val items = when (list) {
            is SanskritValue.Suchi -> list.items
            is SanskritValue.Gana -> list.elements
            else -> return failure("A list to divide is required in KARMAN.")
        }
        val count = context.nominalBindings[role]?.let { context.resolveValues(it).singleOrNull() }
            as? SanskritValue.Sankhya ?: return failure("The division needs one number.")
        if (count.value < 1) return failure("A list is divided into at least one part.")
        val memberType = (list as? SanskritValue.Suchi)?.memberType
        val pieces: List<List<SanskritValue>> = when (this) {
            is Parts -> {
                if (count.value > items.size) return failure(
                    "${items.size} member(s) cannot make ${count.value} parts without an empty one.")
                val n = count.value.toInt()
                val base = items.size / n
                val extra = items.size % n
                var start = 0
                List(n) { index -> (base + if (index < extra) 1 else 0).let { size ->
                    items.subList(start, start + size).also { start += size } } }
            }
            is Groups -> items.chunked(count.value.coerceAtMost(Int.MAX_VALUE.toLong()).toInt())
        }
        val result = SanskritValue.Suchi(pieces.map { SanskritValue.Suchi(it, memberType) })
        return ExecutionResult.Success(result.toDisplayText(), operation.name,
            listOf("Divided ${items.size} member(s) into ${pieces.size} piece(s)."), result)
    }

    private fun failure(message: String) = ExecutionResult.Failure(ExecutionError.INVALID_VALUE, message)
}
