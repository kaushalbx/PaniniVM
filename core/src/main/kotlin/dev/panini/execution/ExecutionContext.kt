package dev.panini.execution

import dev.panini.core.Karaka
import dev.panini.execution.external.ExternalCapabilityDispatcher
import dev.panini.execution.persistence.StateStore
import dev.panini.sutra.runtime.GranthaId
import dev.panini.sutra.runtime.SutraGranthaRegistry

/** Inputs visible while one dhātu meaning is executed. */
data class ExecutionContext(
    val bindings: Map<Karaka, ExecutionExpression> = emptyMap(),
    val selectedOperation: String? = null,
    val variables: Map<String, SanskritValue> = emptyMap(),
    val metadata: Map<String, String> = emptyMap(),
    val stateStore: StateStore? = null,
    val externalDispatcher: ExternalCapabilityDispatcher? = null,
    val sutraRegistry: SutraGranthaRegistry? = null,
    val currentGrantha: GranthaId? = null,
    val operationCatalog: OperationCatalog = OperationCatalog.default,
    val linguisticServices: LinguisticServices = LinguisticServices(),
    val sankhyaRenderer: SankhyaResultRenderer = SankhyaResultRenderer { value ->
        SankhyaResultRenderer.defaultRenderer.render(value)
    },
    val nominalBindings: Map<NominalOperandRole, ExecutionExpression> = emptyMap(),
    val copularPredicate: CopularPredicate? = null,
    val historyParticipants: List<HistoryParticipant> = emptyList(),
) {
    val operandExpressions: List<ExecutionExpression> get() = bindings.values.toList() + nominalBindings.values + historyParticipants.map { it.expression }
    fun resolveValues(expression: ExecutionExpression): List<SanskritValue> = when (expression) {
        is ExecutionExpression.Pada -> listOf(
            expression.value ?: SanskritValue.of(expression.prakriti, expression.samjnas),
        )
        is ExecutionExpression.Coordination -> expression.members.flatMap(::resolveValues)
        is ExecutionExpression.Reference -> variables[expression.name]?.let(::listOf)
            ?: emptyList()
        is ExecutionExpression.TypedOperand -> listOf(expression.currentValue())
        is ExecutionExpression.Superlative -> listOf(superlative(expression))
    }

    /** The extreme member of the group; लोप when the group is empty and so has none. */
    fun superlative(expression: ExecutionExpression.Superlative): SanskritValue =
        superlativeOf(resolveValues(expression.group).singleOrNull(), expression.predicate, expression.key)

    fun resolve(expression: ExecutionExpression): List<String> =
        resolveValues(expression).map { it.toDisplayText() }

    /** Resolves every coordinated participant, without dropping missing references. */
    fun resolveCompleteValues(expression: ExecutionExpression): List<SanskritValue>? = when (expression) {
        is ExecutionExpression.Reference -> variables[expression.name]?.let(::listOf)
        is ExecutionExpression.Coordination -> {
            val values = mutableListOf<SanskritValue>()
            for (member in expression.members) {
                val resolved = resolveCompleteValues(member) ?: return null
                if (resolved.isEmpty()) return null
                values.addAll(resolved)
            }
            values
        }
        else -> resolveValues(expression)
    }

    fun literals(expression: ExecutionExpression): List<ExecutionExpression.Pada>? = when (expression) {
        is ExecutionExpression.Pada -> listOf(expression)
        is ExecutionExpression.Coordination -> expression.members.fold(emptyList()) { accumulated, member ->
            val resolved = literals(member) ?: return null
            accumulated + resolved
        }
        is ExecutionExpression.Reference -> variables[expression.name]?.let { typed ->
            listOf(ExecutionExpression.Pada(typed.toDisplayText(), typed.samjnas, typed))
        }
        is ExecutionExpression.TypedOperand -> expression.currentValue().let { value ->
            listOf(ExecutionExpression.Pada(value.toDisplayText(), value.samjnas, value))
        }
        is ExecutionExpression.Superlative -> superlative(expression).let { value ->
            listOf(ExecutionExpression.Pada(value.toDisplayText(), value.samjnas, value))
        }
    }

    private fun ExecutionExpression.TypedOperand.currentValue(): SanskritValue =
        referenceName?.let(variables::get) ?: value
}

/** One rule for both backends: the first of equal extremes is chosen, so the choice is stable. */
fun superlativeOf(group: SanskritValue?, predicate: CopularPredicate, key: String? = null): SanskritValue {
    val members = when (group) {
        is SanskritValue.Suchi -> group.items
        is SanskritValue.Gana -> group.elements
        else -> throw IllegalArgumentException("A superlative chooses from one list.")
    }
    val sign = if (predicate == CopularPredicate.LESS_THAN) -1 else 1
    // By a key: each member must hold it, and its value there is what is compared.
    fun measure(member: SanskritValue): SanskritValue = if (key == null) member else {
        val keyValue = SanskritValue.Shabda(key)
        require(member is SanskritValue.Rupa && Kosha.hasKey(member, keyValue)) {
            "A superlative by '$key' needs every member to hold that key; ${member.toDisplayText()} does not."
        }
        Kosha.lookup(member, keyValue)
    }
    return members.fold(SanskritValue.Lopa as SanskritValue) { best, member ->
        if (best == SanskritValue.Lopa) member else {
            val order = requireNotNull(compareNumericValues(measure(member), measure(best))) { "A superlative compares numbers." }
            if (order * sign > 0) member else best
        }
    }
}
