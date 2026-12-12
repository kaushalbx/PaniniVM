package dev.panini.execution

import dev.panini.core.Vibhakti
import dev.panini.core.Vacana
import dev.panini.execution.binding.CanonicalDhatuIdentity
import dev.panini.execution.binding.canonicalDhatuIdentity
import dev.panini.vyakaranam.ast.SubantaPada
import dev.panini.vyakaranam.ast.SamuccitaSubanta
import dev.panini.vyakaranam.ast.Pada
import dev.panini.vyakaranam.ast.TingantaPada
import dev.panini.vyakaranam.ast.Ukti

data class PrakriyaInvocationShape(
    val operationStem: String,
    val domainStem: String?,
    val karmaText: String,
    val argumentPadas: List<Pada>,
    val ukti: Ukti,
    /** The arguments as written; they differ from [argumentPadas] only where an action noun's objects stand in the genitive. */
    val writtenArgumentPadas: List<Pada> = argumentPadas,
)

/** Extracts invocation identity and grammatical roles from the parsed utterance. */
object PrakriyaInvocationMatcher {
    /** Matches invocation identity directly from the canonical AST. */
    fun match(
        ukti: Ukti,
        knownOperationStems: Set<String>,
        knownDomainStems: Set<String> = emptySet(),
    ): PrakriyaInvocationShape? {
        val padas = ukti.grammaticalVakyas().flatMap { it.padas }
        val head = padas.filterIsInstance<TingantaPada>().singleOrNull() ?: return null
        if (head.canonicalDhatuIdentity() != CanonicalDhatuIdentity.KRU ||
            head.upasargas.isNotEmpty() || head.dhatu.sanadiAffixes.isNotEmpty()) return null

        val instrumentals = padas.withIndex().filter { (_, pada) ->
            pada is SubantaPada && pada.sup.supports(Vibhakti.TRTIYA) &&
                pada.pratipadika.prakriyaIdentity() in knownOperationStems
        }
        if (instrumentals.isEmpty()) return matchActionNoun(ukti, padas, knownOperationStems, knownDomainStems)
        if (instrumentals.size > 1) reject(AMBIGUOUS_PROCEDURE,
            "Ambiguous procedure invocation: multiple known instrumental procedure names.", instrumentals.map { it.value })
        val instrumental = instrumentals.single()
        val operationPada = instrumental.value as SubantaPada
        if (!operationPada.sup.supports(Vibhakti.TRTIYA, Vacana.EKAVACANA)) reject(INVALID_PROCEDURE_NUMBER,
            "A procedure invocation requires one instrumental singular procedure; dual/plural invocation is not supported.",
            listOf(operationPada))
        val resultModifiers = dev.panini.execution.binding.NamedActionResultReferenceResolver.resolve(padas)
            .map { it.modifier }.toSet()
        // A genitive that names a declared domain is the domain wherever it stands.
        val declaredDomains = padas.withIndex().filter { (_, pada) -> pada !in resultModifiers && isDomain(pada, knownDomainStems) }
        val domainEntries = declaredDomains.ifEmpty { padas.withIndex().filter { (index, pada) ->
                pada is SubantaPada && pada !in resultModifiers && pada.sup.supports(Vibhakti.SASTHI) &&
                    (padas.getOrNull(index + 1) as? SubantaPada)?.sup?.supports(Vibhakti.DVITIYA) != true
        } }
        if (domainEntries.size > 1) reject(dev.panini.execution.binding.CaseFormConstruction.AMBIGUOUS_ATTACHMENT,
            "Ambiguous procedure domain: multiple unassigned genitive modifiers.", domainEntries.map { it.value })
        val domainEntry = domainEntries.singleOrNull()
        val domainPada = domainEntry?.value as? SubantaPada
        if (domainPada != null && !domainPada.sup.supports(Vibhakti.SASTHI, Vacana.EKAVACANA)) reject(INVALID_PROCEDURE_NUMBER,
            "A procedure invocation requires one genitive singular domain; dual/plural domains are not supported.",
            listOf(domainPada))
        val operands = padas.filterIndexed { index, pada ->
            index != instrumental.index && index != domainEntry?.index && pada !is TingantaPada
        }
        val written = operands.flatMap(::argumentPadas)
        // द्वे गणनेन क्रियेताम्: the passive verb expresses the object, so it stands in the nominative (2.3.46).
        val passive = head.vikarana == dev.panini.vyakaranam.ast.Vikarana.YAK
        val objects = if (!passive) written else written.map { objectFrom(it, Vibhakti.PRATHAMA) ?: it }
        val karmaText = (if (passive) objects else operands).joinToString(" ") { normalizeIdentity(it.sourceText) }.trim()
        return PrakriyaInvocationShape(
            operationStem = operationPada.pratipadika.prakriyaIdentity(),
            domainStem = domainPada?.pratipadika?.prakriyaDomainIdentity(),
            karmaText = karmaText,
            argumentPadas = objects,
            ukti = ukti,
            writtenArgumentPadas = written,
        )
    }

    private fun isDomain(pada: Pada, knownDomainStems: Set<String>): Boolean = pada is SubantaPada &&
        pada.sup.supports(Vibhakti.SASTHI) && pada.pratipadika.prakriyaDomainIdentity() in knownDomainStems

    /**
     * द्वयोः त्रयाणां च योगं कुरु: the procedure is the thing done, and what it is done to stands in the genitive
     * (2.3.65 कर्तृकर्मणोः कृति). The objects are handed on as the accusatives they would be beside the verb itself.
     */
    private fun matchActionNoun(ukti: Ukti, padas: List<Pada>, knownOperationStems: Set<String>,
        knownDomainStems: Set<String>): PrakriyaInvocationShape? {
        // द्वयोः गणनं क्रियताम्: in the passive the action is the expressed object.
        val passive = padas.any { it is TingantaPada && it.vikarana == dev.panini.vyakaranam.ast.Vikarana.YAK }
        val action = padas.filterIsInstance<SubantaPada>().singleOrNull { pada ->
            pada.sup.supports(if (passive) Vibhakti.PRATHAMA else Vibhakti.DVITIYA, Vacana.EKAVACANA) && pada.pratipadika.prakriyaIdentity() in knownOperationStems
        } ?: return null
        val rest = padas.filter { it !== action && it !is TingantaPada && it !is dev.panini.vyakaranam.ast.AvyayaPada }
        val domains = rest.filter { isDomain(it, knownDomainStems) }
        if (domains.size > 1) reject(dev.panini.execution.binding.CaseFormConstruction.AMBIGUOUS_ATTACHMENT,
            "Ambiguous procedure domain: multiple unassigned genitive modifiers.", domains)
        val written = rest.filter { pada -> domains.none { it === pada } }.flatMap(::argumentPadas)
        if (written.isEmpty()) return null
        val objects = written.map { objectFrom(it, Vibhakti.SASTHI) ?: return null }
        return PrakriyaInvocationShape(
            operationStem = action.pratipadika.prakriyaIdentity(),
            domainStem = (domains.singleOrNull() as? SubantaPada)?.pratipadika?.prakriyaDomainIdentity(),
            karmaText = objects.joinToString(" ") { normalizeIdentity(it.sourceText) },
            argumentPadas = objects,
            ukti = ukti,
            writtenArgumentPadas = written,
        )
    }

    /** A word written in [case], as the accusative it would be beside the active verb. */
    private fun objectFrom(pada: Pada, case: Vibhakti): Pada? {
        val sup = (pada as? dev.panini.vyakaranam.ast.SupBearingPada)?.sup ?: return null
        val vacana = sup.affixCandidates.firstOrNull { it.vibhakti == case }?.vacana ?: return null
        val text = dev.panini.core.SupAffix.entries.first { it.vibhakti == Vibhakti.DVITIYA && it.vacana == vacana }.upadesha
        val accusative = dev.panini.vyakaranam.ast.SupPratyaya(text, text)
        fun source(written: String) = written.substringBeforeLast("+").trim() + " + " + text
        return when (pada) {
            is SubantaPada -> pada.copy(sourceText = source(pada.sourceText), sup = accusative).inheritLocation(pada)
            is dev.panini.vyakaranam.ast.SankhyaPada -> pada.copy(sourceText = source(pada.sourceText), sup = accusative)
                .locatedAt(pada.sourceSpan)
            else -> null
        }
    }

    /** Code for a call naming more than one known procedure. */
    const val AMBIGUOUS_PROCEDURE: String = "AMBIGUOUS_PROCEDURE"
    /** Code for a procedure name or domain written in the dual or plural. */
    const val INVALID_PROCEDURE_NUMBER: String = "INVALID_PROCEDURE_NUMBER"

    private fun reject(code: String, message: String, padas: List<Pada>): Nothing {
        val spans = padas.mapNotNull { (it as? dev.panini.vyakaranam.ast.SourceLocatedNode)?.sourceSpan }
        throw PvmSemanticException(ExecutionDiagnostic(
            code = code,
            message = message,
            span = spans.takeIf { it.isNotEmpty() }?.let {
                dev.panini.vyakaranam.ast.DocumentSourceSpan(it.minOf { s -> s.start }, it.maxOf { s -> s.endExclusive })
            },
            offendingText = padas.joinToString(" ") { it.sourceText },
        ))
    }

    internal fun normalizeIdentity(value: String): String =
        value.split('+').joinToString(" + ") { it.trim() }.trim()

    private fun argumentPadas(pada: Pada): List<Pada> = when (pada) {
        is SamuccitaSubanta -> pada.members
        else -> listOf(pada)
    }

}
