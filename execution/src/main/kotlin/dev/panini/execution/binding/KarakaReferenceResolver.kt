package dev.panini.execution.binding

import dev.panini.core.Karaka
import dev.panini.core.Vibhakti
import dev.panini.execution.ExecutionExpression
import dev.panini.vyakaranam.ast.KridantaPratipadika
import dev.panini.vyakaranam.ast.Pada
import dev.panini.vyakaranam.ast.SubantaPada
import dev.panini.vyakaranam.ast.SamuccitaSubanta

internal data class KarakaReferenceResolution(
    val expressions: Map<SubantaPada, ExecutionExpression>,
    val consumedGenitives: Set<SubantaPada>,
    val consumedQualifiers: Set<Pada>,
)

/** Morphological history relation, independent of interpreter memory. */
data class KarakaHistoryReference(
    val referent: SubantaPada,
    val genitive: SubantaPada,
    val karaka: Karaka,
    val dhatuUpadesha: String?,
    val qualifier: Pada?,
    val ordinalFromOldest: Long?,
    val previous: Boolean,
    val orderingValid: Boolean,
) {
    val actionIdentity: dev.panini.core.ActionIdentity
        get() = (genitive.pratipadika as KridantaPratipadika).resolveActionHistoryIdentity()
}

/** Resolves phrases such as योजनस्य कर्म into participants of a remembered kriyā. */
object KarakaReferenceResolver {
    fun references(sourcePadas: List<Pada>, subantas: List<SubantaPada> = sourcePadas.flatMap {
        if (it is SamuccitaSubanta) it.members else listOf(it)
    }.filterIsInstance<SubantaPada>()): List<KarakaHistoryReference> {
        val padas = sourcePadas.flatMap { if (it is SamuccitaSubanta) it.members else listOf(it) }
        val referentCount = subantas.count {
            Karaka.fromPratipadika(it.pratipadika.baseText()) != null
        }
        val actionModifiers = subantas.filter {
            it.hasVibhakti(Vibhakti.SASTHI) && it.pratipadika is KridantaPratipadika
        }
        // योजनस्य कर्म: the genitive is a kṛdanta action and the head a kāraka noun. With several of each, a head takes
        // the genitive of its own phrase: written before it with only words agreeing with the head in between
        // (युज् + ल्युट् + ङस् प्रथम + अम् कर्मन् + अम्). A head outside any such phrase has no evidence for either.
        fun phraseGenitive(referent: SubantaPada): SubantaPada? = HistoryPhrase.before(referent, padas).genitive
        val heads = subantas.filter { Karaka.fromPratipadika(it.pratipadika.baseText()) != null }
        if (actionModifiers.isNotEmpty()) MemoryOrderQualifierResolver.requireClaimed(heads, padas)
        val phrased = if (actionModifiers.size > 1) subantas.filter { Karaka.fromPratipadika(it.pratipadika.baseText()) != null }
            .map { it to phraseGenitive(it) } else emptyList()
        if (referentCount >= 1 && actionModifiers.size > 1 &&
            (phrased.any { it.second == null } || actionModifiers.any { m -> phrased.none { it.second === m } })) {
            val spans = actionModifiers.mapNotNull { (it as? dev.panini.vyakaranam.ast.SourceLocatedNode)?.sourceSpan }
            throw dev.panini.execution.PvmSemanticException(dev.panini.execution.ExecutionDiagnostic(
                code = CaseFormConstruction.AMBIGUOUS_ATTACHMENT,
                message = "क्रिया न निश्चिता। (Ambiguous participant-history reference: ${actionModifiers.size} genitive actions " +
                    "(${actionModifiers.joinToString { it.sourceText }}) could each modify the kāraka; write one per sentence)",
                span = spans.takeIf { it.isNotEmpty() }?.let {
                    dev.panini.vyakaranam.ast.DocumentSourceSpan(it.minOf { s -> s.start }, it.maxOf { s -> s.endExclusive })
                },
                offendingText = actionModifiers.joinToString(" ") { it.sourceText },
            ))
        }
        return subantas.mapNotNull { referent ->
            val karaka = Karaka.fromPratipadika(referent.pratipadika.baseText()) ?: return@mapNotNull null
            val genitive = actionModifiers.singleOrNull() ?: phrased.firstOrNull { it.first === referent }?.second ?: return@mapNotNull null
            val derivation = genitive.pratipadika as KridantaPratipadika
            val actionDhatu = derivation.resolveActionHistoryDhatu()
            val order = MemoryOrderQualifierResolver.forHead(referent, genitive, padas, referentCount == 1)
            KarakaHistoryReference(referent, genitive, karaka,
                actionDhatu.upadesha,
                order.pada.takeIf { order.isExplicit }, order.ordinalNumber, order.previous, order.agreesWith(referent))
        }
    }

    /** History modifiers are not positional or named procedure placeholders. */
    fun protectedPadas(padas: List<Pada>): Set<Pada> {
        val protected = java.util.Collections.newSetFromMap(java.util.IdentityHashMap<Pada, Boolean>())
        references(padas).forEach { reference ->
            protected.add(reference.referent)
            protected.add(reference.genitive)
            reference.qualifier?.let(protected::add)
        }
        return protected
    }

    internal fun resolve(
        padas: List<Pada>,
        subantas: List<SubantaPada>,
        ctx: BindingContext,
    ): KarakaReferenceResolution {
        // Equal morphological words can denote different discourse occurrences.
        val expressions = java.util.IdentityHashMap<SubantaPada, ExecutionExpression>()
        val consumedGenitives = java.util.Collections.newSetFromMap(java.util.IdentityHashMap<SubantaPada, Boolean>())
        val consumedQualifiers = java.util.Collections.newSetFromMap(java.util.IdentityHashMap<Pada, Boolean>())
        references(padas, subantas).forEach { reference ->
            val referencePada = reference.referent
            if (!reference.orderingValid) throw MissingActionResultException(
                "The ordering qualifier must resolve and agree with its kāraka reference in case and number.",
            )
            val upadesha = reference.dhatuUpadesha ?: throw MissingActionResultException(
                "The named action in this kāraka reference has no resolved dhātu identity.")
            val order = MemoryOrderQualifier(reference.qualifier, reference.ordinalFromOldest, reference.previous)
            val identity = reference.actionIdentity
            val remembered = (if (identity.upasargas.isNotEmpty() || identity.sanadi.isNotEmpty())
                order.select(ctx.memory, identity) else order.select(ctx.memory, upadesha)) ?: throw MissingActionResultException(
                "No remembered action is available for this kāraka reference.",
            )
            val captured = remembered.participants[reference.karaka]
            if (!captured.isNullOrEmpty()) {
                val members = captured.map { ExecutionExpression.Pada(it.toDisplayText(), it.samjnas, it) }
                expressions[referencePada] = if (members.size == 1) members.single() else ExecutionExpression.Coordination(members)
                consumedGenitives += reference.genitive
                reference.qualifier?.let(consumedQualifiers::add)
                return@forEach
            }
            throw MissingActionResultException(
                "The remembered action has no captured participant values for the requested kāraka relation.",
            )
        }
        return KarakaReferenceResolution(expressions, consumedGenitives, consumedQualifiers)
    }

}
