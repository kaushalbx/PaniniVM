package dev.panini.execution

import dev.panini.vyakaranam.ast.semanticKey

/** Opaque identity of one runtime local referent, independent of its current value. */
class LocalReferentIdentity internal constructor()

class LocalScopeIdentity internal constructor()

/** Grammatical evidence is separate from payload type and collection cardinality. */
data class LocalReferent(
    val identity: LocalReferentIdentity,
    val owner: LocalScopeIdentity,
    val declaration: dev.panini.vyakaranam.ast.SubantaPada?,
    val grammaticalNumbers: Set<dev.panini.core.Vacana>,
    val grammaticalGenders: Set<dev.panini.core.Linga>,
    val value: SanskritValue,
) {
    val gender: dev.panini.core.Linga? get() = grammaticalGenders.singleOrNull()
}

/** Call-owned parameter slots; named and positional references address the same slot. */
class ProcedureLocalBindings private constructor(
    private val slots: Map<String, Slot>,
    val scopeIdentity: LocalScopeIdentity,
    private val parent: ProcedureLocalBindings? = null,
    private val procedureBoundary: Boolean = false,
    /** These bindings without the names one invocation gave its antecedents ([withReferentAliases]). */
    private val unaliased: ProcedureLocalBindings? = null,
) {
    private class Slot(var value: SanskritValue, val owner: LocalScopeIdentity,
        val declaration: dev.panini.vyakaranam.ast.SubantaPada?,
        val identity: LocalReferentIdentity = LocalReferentIdentity()) {
        private val agreement by lazy(LazyThreadSafetyMode.PUBLICATION) { ReferentAgreement.fromDeclaration(declaration) }
        fun referent(): LocalReferent {
            return LocalReferent(identity, owner, declaration, agreement.numbers, agreement.genders, value)
        }
    }

    val values: Map<String, SanskritValue> = object : AbstractMap<String, SanskritValue>() {
        override fun get(key: String): SanskritValue? = slots[key]?.value
        override val entries: Set<Map.Entry<String, SanskritValue>>
            get() = slots.mapValues { it.value.value }.entries
    }
    // The slots of a scope are fixed when it is made; only the values in them change.
    val names: Set<String> by lazy(LazyThreadSafetyMode.PUBLICATION) { parent?.names.orEmpty() + slots.keys }
    private val visibleSlots: List<Slot> by lazy(LazyThreadSafetyMode.PUBLICATION) { names.mapNotNull(::slot).distinctBy { it.identity } }
    private val visibleIdentities: Set<LocalReferentIdentity> by lazy(LazyThreadSafetyMode.PUBLICATION) {
        visibleSlots.mapTo(mutableSetOf()) { it.identity } }
    private fun slot(name: String): Slot? = slots[name] ?: parent?.slot(name)

    /** What a called procedure may see of its caller: a caller's own names for its antecedents are not among them. */
    fun forCall(): ProcedureLocalBindings = unaliased ?: this
    val invocationAliases: Set<String> get() = unaliased?.let { slots.keys - it.slots.keys }.orEmpty()
    val hasProcedureOwner: Boolean get() = procedureBoundary || parent?.hasProcedureOwner == true

    /** Lexical children may shadow a role; an unrelated dynamic caller must not. */
    fun isDeclaredInProcedure(name: String): Boolean =
        name in slots || (!procedureBoundary && parent?.isDeclaredInProcedure(name) == true)

    /** Uses the same nearest-binding rule as assignment; aliases share identity. */
    fun identity(name: String): LocalReferentIdentity? = slots[name]?.identity ?: parent?.identity(name)

    /** Exact source names exclude internal positional aliases such as एक, द्वि, … . */
    fun declaredIdentity(name: String): LocalReferentIdentity? =
        if (name !in declaredNames) null else declared[name] ?: parent?.declaredIdentity(name)

    /** The names declared in this scope itself, each with its first slot. */
    private val declared: Map<String, LocalReferentIdentity> by lazy(LazyThreadSafetyMode.PUBLICATION) { buildMap {
        slots.values.forEach { slot -> slot.declaration?.pratipadika?.semanticKey()?.let { putIfAbsent(it, slot.identity) } }
    } }

    /** The names declared here or in a caller. A procedure that calls itself declares the same ones again. */
    private val declaredNames: Set<String> by lazy(LazyThreadSafetyMode.PUBLICATION) {
        val above = parent?.declaredNames.orEmpty()
        if (above.containsAll(declared.keys)) above else above + declared.keys
    }

    fun referent(name: String): LocalReferent? = slots[name]?.referent() ?: parent?.referent(name)

    /** Visible bindings, deduplicated by identity rather than alias spelling or value equality. */
    fun visibleReferents(): List<LocalReferent> = visibleSlots.map { it.referent() }

    /** A procedure's pronouns cannot acquire antecedents from its dynamic caller. */
    fun anaphoricReferents(): List<LocalReferent> {
        val inherited = if (procedureBoundary) emptyList() else parent?.anaphoricReferents().orEmpty()
        val local = slots.values.map { it.referent() }.distinctBy { it.identity }
        return (local + inherited).distinctBy { it.identity }.filter { it.identity in visibleIdentities }
    }

    fun resolveReferent(agreement: ReferentAgreement): ReferentAgreementResolution<LocalReferentIdentity> =
        ReferentAgreementResolver.resolve(agreement, anaphoricReferents().map {
            AgreementCandidate(it.identity, ReferentAgreement(it.grammaticalNumbers, it.grammaticalGenders))
        })

    /** Invocation-owned aliases address existing visible cells, never copied values. */
    fun withReferentAliases(aliases: Map<String, LocalReferentIdentity>): ProcedureLocalBindings {
        val visible = visibleIdentities
        fun cell(identity: LocalReferentIdentity): Slot? =
            slots.values.firstOrNull { it.identity === identity } ?: parent?.findCell(identity)
        val additions = aliases.mapValues { (name, identity) ->
            require(name !in names) { "Referent alias collides with a visible binding: '$name'." }
            require(identity in visible) { "Referent alias requires a visible antecedent." }
            requireNotNull(cell(identity))
        }
        return ProcedureLocalBindings(slots + additions, scopeIdentity, parent, procedureBoundary, unaliased = forCall())
    }

    private fun findCell(identity: LocalReferentIdentity): Slot? =
        slots.values.firstOrNull { it.identity === identity } ?: parent?.findCell(identity)

    fun accept(assignments: Map<String, SanskritValue>) {
        assignments.forEach { (name, value) ->
            val slot = slots[name]
            if (slot != null) slot.value = value
            else parent?.accept(mapOf(name to value))
        }
    }

    companion object {
        fun member(parent: ProcedureLocalBindings?, name: String, value: SanskritValue,
            declaration: dev.panini.vyakaranam.ast.SubantaPada? = null): ProcedureLocalBindings {
            val owner = LocalScopeIdentity()
            return ProcedureLocalBindings(mapOf(name to Slot(value, owner, declaration)), owner, parent)
        }

        fun create(parameters: List<PrakriyaParameter>, arguments: List<SanskritValue>,
            parent: ProcedureLocalBindings? = null,
            declarations: Map<String, dev.panini.vyakaranam.ast.SubantaPada> = emptyMap()): ProcedureLocalBindings {
            requireUniqueParameters(parameters)
            val slots = linkedMapOf<String, Slot>()
            val owner = LocalScopeIdentity()
            arguments.forEachIndexed { index, value ->
                val names = setOfNotNull(parameters.getOrNull(index)?.nameStem,
                    PrakriyaAstArgumentBinder.referenceKey(index))
                val slot = Slot(value, owner, parameters.getOrNull(index)?.nameStem?.let(declarations::get))
                names.forEach { name -> slots[name] = slot }
            }
            return ProcedureLocalBindings(slots, owner, parent, procedureBoundary = true)
        }
    }
}
