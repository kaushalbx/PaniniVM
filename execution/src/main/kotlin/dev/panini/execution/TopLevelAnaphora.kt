package dev.panini.execution

import dev.panini.execution.binding.NominalGenderAgreement
import dev.panini.execution.binding.NumeralAstNormalizer
import dev.panini.vyakaranam.ast.*

/**
 * Top-level तद् refers back to a participant of the preceding top-level sentence (तद् is
 * पूर्वप्रक्रान्तपरामर्शी: it takes up what was just introduced). When nothing there agrees, the sentences before
 * it are considered together, back to the start or to a procedure definition: one agreeing participant is
 * taken up, and several are an error. Which of them was named last never decides.
 *
 * Candidates are nominal participants, excluding फल, which always names the latest result, and literal
 * numerals. Number comes from each antecedent's own sup and gender only from lexical evidence
 * ([NominalGenderAgreement]). Selection uses the same [ReferentAgreementResolver] as procedure and foreach
 * scopes. A तद् nothing agrees with is left to the procedure, foreach or session scope, which resolves it or
 * reports it missing. A resolved तद् is rewritten to the antecedent's name with its own sup, so it names the
 * same live variable in both backends.
 *
 * Loops, foreach, and reductions are left untouched: their तद् is resolved in their own local scope.
 */
internal object TopLevelAnaphora {
    /** Rewrites each top-level sentence's तद् against the sentences written before it. */
    fun resolve(items: List<VyakaranamNode>): List<VyakaranamNode> {
        val earlier = mutableListOf<Ukti>()
        return items.map { item ->
            val resolved = if (item is Ukti) resolveSentence(item, earlier) else item
            if (resolved is Ukti) earlier += resolved else earlier.clear()
            resolved
        }
    }

    /**
     * The lexical genders of the antecedents the sentence's top-level तद् resolve to, for rendering the
     * pronoun in its antecedent's gender (सङ्ख्या … ताम्). Empty when nothing resolves.
     */
    fun antecedentLingas(sentence: Ukti, earlier: List<Ukti>): Set<dev.panini.core.Linga> {
        if (!isLinear(sentence.body) || anaphors(sentence.body).isEmpty()) return emptySet()
        return invocations(sentence.body).flatMapTo(mutableSetOf()) { invocation ->
            when (val analysis = analyze(invocation, earlier)) {
                is AnaphoricOperandProjection.Analysis.Resolved -> {
                    val genders = antecedents(earlier).associate { it.identity to it.agreement.genders }
                    analysis.projection.operands.mapNotNull { genders[it.identity]?.singleOrNull() }
                }
                is AnaphoricOperandProjection.Analysis.Invalid -> emptyList()
            }
        }
    }

    /** The preceding sentence first; only when nothing in it agrees, every sentence before. */
    private fun analyze(invocation: Invocation, earlier: List<Ukti>): AnaphoricOperandProjection.Analysis<String> {
        val nearest = AnaphoricOperandProjection.analyze(invocation, antecedents(earlier.takeLast(1)), referenceName = { it })
        val missing = (nearest as? AnaphoricOperandProjection.Analysis.Invalid)?.diagnostic?.code ==
            AnaphoricOperandProjection.DiagnosticCode.MISSING_ANTECEDENT
        return if (missing && earlier.size > 1)
            AnaphoricOperandProjection.analyze(invocation, antecedents(earlier), referenceName = { it }) else nearest
    }

    private fun resolveSentence(sentence: Ukti, earlier: List<Ukti>): Ukti {
        if (!isLinear(sentence.body) || anaphors(sentence.body).isEmpty()) return sentence
        return sentence.copy(body = rewrite(sentence.body, earlier))
    }

    private fun isLinear(node: ProgramNode): Boolean = when (node) {
        is Invocation -> true
        is Sequence -> node.statements.all(::isLinear)
        is Conditional -> isLinear(node.condition) && isLinear(node.consequent) &&
            (node.alternate?.let(::isLinear) ?: true) && node.conjuncts.all(::isLinear)
        else -> false
    }

    private fun invocations(node: ProgramNode): List<Invocation> = when (node) {
        is Invocation -> listOf(node)
        is Sequence -> node.statements.flatMap(::invocations)
        is Conditional -> invocations(node.condition) + node.conjuncts + invocations(node.consequent) +
            node.alternate?.let(::invocations).orEmpty()
        else -> emptyList()
    }

    private fun nominals(invocation: Invocation): List<SubantaPada> = invocation.vakya.padas.flatMap { pada ->
        when (pada) {
            is SubantaPada -> listOf(pada)
            is SamuccitaSubanta -> pada.members.filterIsInstance<SubantaPada>()
            else -> emptyList()
        }
    }

    private fun anaphors(node: ProgramNode): List<SubantaPada> =
        invocations(node).flatMap(::nominals).filter { AnaphoricOperandProjection.agreement(it) != null }

    /** One candidate per named participant; its numbers are those its sups in those sentences allow. */
    private fun antecedents(sentences: List<Ukti>): List<AgreementCandidate<String>> {
        val byName = linkedMapOf<String, MutableList<SubantaPada>>()
        sentences.flatMap { invocations(it.body) }.flatMap(::nominals).forEach { pada ->
            val stem = pada.pratipadika as? MulaPratipadika ?: return@forEach
            if (stem.vikaras.isNotEmpty() || stem.text == "फल" || stem.text == "तद्") return@forEach
            if (NumeralAstNormalizer.resolve(stem) != null) return@forEach
            byName.getOrPut(stem.text) { mutableListOf() } += pada
        }
        return byName.map { (name, occurrences) ->
            AgreementCandidate(name, ReferentAgreement(
                occurrences.flatMapTo(mutableSetOf()) { pada -> pada.sup.affixCandidates.map { it.vacana } },
                NominalGenderAgreement.genders(occurrences.first()),
            ))
        }
    }

    private fun rewrite(node: ProgramNode, earlier: List<Ukti>): ProgramNode = when (node) {
        is Invocation -> when (val analysis = analyze(node, earlier)) {
            is AnaphoricOperandProjection.Analysis.Resolved -> analysis.projection.invocation
            is AnaphoricOperandProjection.Analysis.Invalid -> when (analysis.diagnostic.code) {
                // Nothing written before agrees: the तद् is not a top-level reference here,
                // so the procedure, foreach or session scope resolves it, or reports it missing.
                AnaphoricOperandProjection.DiagnosticCode.MISSING_ANTECEDENT -> node
                else -> throw PvmSemanticException(ExecutionDiagnostic(
                    code = analysis.diagnostic.code.name,
                    message = analysis.diagnostic.message +
                        " A top-level तद् refers to a participant of an earlier sentence" +
                        analysis.diagnostic.candidates.takeIf { it.isNotEmpty() }
                            ?.joinToString(", ", prefix = " (candidates: ", postfix = ")").orEmpty() + ".",
                    span = analysis.diagnostic.span,
                    offendingText = analysis.diagnostic.offendingText,
                ))
            }
        }
        is Sequence -> node.copy(statements = node.statements.map { rewrite(it, earlier) })
        is Conditional -> node.copy(
            condition = rewrite(node.condition, earlier),
            consequent = rewrite(node.consequent, earlier),
            alternate = node.alternate?.let { rewrite(it, earlier) },
            conjuncts = node.conjuncts.map { rewrite(it, earlier) as Invocation },
        )
        else -> node
    }
}
