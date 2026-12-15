package dev.panini.execution

import dev.panini.core.SanadiAffix
import dev.panini.core.SupAffix
import dev.panini.core.Vibhakti
import dev.panini.execution.binding.CanonicalDhatuIdentity
import dev.panini.execution.binding.canonicalDhatuIdentity
import dev.panini.execution.binding.referenceKey
import dev.panini.vyakaranam.ast.AkhyataVakya
import dev.panini.vyakaranam.ast.AvyayaPada
import dev.panini.vyakaranam.ast.DocumentSourceSpan
import dev.panini.vyakaranam.ast.Invocation
import dev.panini.vyakaranam.ast.Pada
import dev.panini.vyakaranam.ast.SamuccitaSubanta
import dev.panini.vyakaranam.ast.SemanticDiagnostic
import dev.panini.vyakaranam.ast.Sequence
import dev.panini.vyakaranam.ast.SequenceConnector
import dev.panini.vyakaranam.ast.SubantaPada
import dev.panini.vyakaranam.ast.SupBearingPada
import dev.panini.vyakaranam.ast.relationSpan

/**
 * एकं वामे द्वे दक्षिणे च स्थापय: one verb over several object-and-place pairs is that many placings. Also refuses a
 * place a sentence would otherwise ignore.
 */
object PairedPlacement {
    private const val IN_ORDER = "यथासङ्ख्यम्"
    const val UNUSED_LOCATIVE: String = "UNUSED_LOCATIVE"
    const val PLACEMENT_ORDER: String = "PLACEMENT_ORDER"

    data class Diagnostic(override val code: String, override val message: String,
        override val span: DocumentSourceSpan?, override val offendingText: String) : SemanticDiagnostic<String>

    sealed interface Analysis {
        data object NotPaired : Analysis
        data class Resolved(val sequence: Sequence) : Analysis
        data class Invalid(val diagnostic: Diagnostic) : Analysis
    }

    fun analyze(node: Invocation): Analysis {
        val sentence = node.vakya as? AkhyataVakya ?: return Analysis.NotPaired
        val verb = sentence.tinganta
        fun invalid(code: String, message: String) =
            Analysis.Invalid(Diagnostic(code, message, node.relationSpan(), node.sourceText))
        if (verb.canonicalDhatuIdentity() == CanonicalDhatuIdentity.MUDR) {
            val nominals = ValuePhrases.project(node, "__pvm_check_").invocation.vakya.padas.flatMap(::members)
            // Only a range, from the ablative to the locative, gives printing a place.
            // A superlative's locative is the group it is chosen from (2.3.41), not a place: अधिकतमं मुद्रय.
            if (nominals.any { place(it) } && nominals.none { (it as? dev.panini.vyakaranam.ast.SubantaPada)?.let { dev.panini.execution.binding.superlativeOrder(it) } != null } &&
                nominals.none { it.sup.supports(Vibhakti.PANCHAMI) } &&
                sentence.padas.none { it is AvyayaPada && it.derivation != null })
                return invalid(UNUSED_LOCATIVE, "मुद्रणस्य सप्तम्यन्तेन सम्बन्धः नास्ति। (Printing has no use for the locative; state a condition with यदि … तर्हि.)")
            return Analysis.NotPaired
        }
        if (verb.canonicalDhatuIdentity() != CanonicalDhatuIdentity.STHA || verb.dhatu.sanadiAffixes != listOf(SanadiAffix.NIC) ||
            verb.upasargas.isNotEmpty()) return Analysis.NotPaired
        val others = sentence.padas.filterNot { it === verb }
        if (others.any { (it as? AvyayaPada)?.form == IN_ORDER }) return inOrder(node, sentence, others)
        if ((others.lastOrNull() as? AvyayaPada)?.form != "च") return Analysis.NotPaired
        val nominals = others.dropLast(1).map { it as? SupBearingPada ?: return Analysis.NotPaired }
        if (nominals.size < 4 || nominals.size % 2 != 0) return Analysis.NotPaired
        val pairs = nominals.chunked(2).map { (first, second) -> when {
            accusative(first) && place(second) -> first to second
            place(first) && accusative(second) -> second to first
            else -> return Analysis.NotPaired
        } }
        return placings(node, sentence, pairs)
    }

    /**
     * एकं द्वे च वामे दक्षिणे च यथासङ्ख्यं स्थापय (1.3.10): the first in the first place, the second in the second. One object for
     * several places is taken apart: पात्रं नाम्नि मूल्ये च यथासङ्ख्यं स्थापय.
     */
    private fun inOrder(node: Invocation, sentence: AkhyataVakya, others: List<Pada>): Analysis {
        fun invalid(diagnostic: ExecutionDiagnostic) =
            Analysis.Invalid(Diagnostic(diagnostic.code, diagnostic.message, node.relationSpan(), node.sourceText))
        if (others.any { it is AvyayaPada && it.form !in setOf(IN_ORDER, "च") }) return Analysis.NotPaired
        val nominals = others.filterNot { it is AvyayaPada }.flatMap { pada -> members(pada).ifEmpty { return Analysis.NotPaired } }
        val places = nominals.filter(::place)
        val values = nominals.filterNot(::place)
        if (places.size < 2 || values.isEmpty() || values.any { !accusative(it) }) return Analysis.NotPaired
        val whole = values.singleOrNull()?.let(::name)
        return when {
            values.size == places.size -> placings(node, sentence, values zip places)
            whole != null -> placings(node, sentence, places.mapIndexed { index, place ->
                ValuePhrases.partPada(whole, index + 1, places.size) to place }, whole)
            else -> invalid(CollectionDiagnostics.unequal(values.size, places.size))
        }
    }

    /** The placings are made in order, so a later object may not be a name an earlier one has just changed. */
    private fun placings(node: Invocation, sentence: AkhyataVakya, pairs: List<Pair<SupBearingPada, SupBearingPada>>,
        whole: String? = null): Analysis {
        val placed = mutableSetOf<String>()
        for ((value, target) in pairs) {
            val read = whole ?: name(value)
            if (read in placed) return Analysis.Invalid(Diagnostic(PLACEMENT_ORDER,
                "'$read' पूर्वम् एव परिवर्तितम्। (This sentence has already changed '$read'; use two sentences.)", node.relationSpan(), node.sourceText))
            name(target)?.let(placed::add)
        }
        val placings = pairs.map { (value, target) -> Invocation(sentence.copy(padas = listOf(value, target, sentence.tinganta))) }
        return Analysis.Resolved(Sequence(node.sourceText, placings, List(placings.size - 1) { SequenceConnector.SAMUCCAYA.surface },
            independentActions = true))
    }

    private fun members(pada: Pada): List<SupBearingPada> = when (pada) {
        is SamuccitaSubanta -> pada.members
        is SupBearingPada -> listOf(pada)
        else -> emptyList()
    }

    private fun place(pada: SupBearingPada) = pada.sup.affixCandidates == listOf(SupAffix.NGI)
    private fun accusative(pada: SupBearingPada) = pada.sup.supports(Vibhakti.DVITIYA)
    private fun name(pada: Pada): String? = (pada as? SubantaPada)?.pratipadika?.referenceKey()
}
