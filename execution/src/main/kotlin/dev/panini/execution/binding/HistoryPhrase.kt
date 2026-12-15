package dev.panini.execution.binding

import dev.panini.analysis.NominalAgreementRule
import dev.panini.core.Karaka
import dev.panini.core.Vibhakti
import dev.panini.execution.ExecutionDiagnostic
import dev.panini.execution.PvmSemanticException
import dev.panini.vyakaranam.ast.DocumentSourceSpan
import dev.panini.vyakaranam.ast.KridantaPratipadika
import dev.panini.vyakaranam.ast.Pada
import dev.panini.vyakaranam.ast.SourceLocatedNode
import dev.panini.vyakaranam.ast.SubantaPada
import dev.panini.vyakaranam.ast.SupBearingPada

/**
 * The noun phrase of a history head (योजनस्य प्रथमं कर्म, योजनस्य फलम्): an optional action genitive followed only by
 * words agreeing with the head in case and number, then the head. Membership is decided by agreement, so a word
 * belongs to a head only when morphology allows it; word position merely delimits the phrase.
 */
internal object HistoryPhrase {
    data class Phrase(val genitive: SubantaPada?, val modifiers: List<Pada>)

    fun isHead(pada: Pada): Boolean = pada is SubantaPada &&
        (Karaka.fromPratipadika(pada.pratipadika.baseText()) != null || PhalaReference.isReference(pada))

    fun isActionGenitive(pada: Pada): Boolean =
        pada is SubantaPada && pada.hasVibhakti(Vibhakti.SASTHI) && pada.pratipadika is KridantaPratipadika

    fun agrees(modifier: Pada, head: Pada): Boolean {
        val m = (modifier as? SupBearingPada)?.sup?.affixCandidates.orEmpty()
        val h = (head as? SupBearingPada)?.sup?.affixCandidates.orEmpty()
        return m.isNotEmpty() && h.isNotEmpty() && NominalAgreementRule.sharedSup(m, h).isNotEmpty()
    }

    fun before(head: Pada, padas: List<Pada>): Phrase {
        val at = padas.indexOfFirst { it === head }
        val modifiers = mutableListOf<Pada>()
        for (index in at - 1 downTo 0) {
            val pada = padas[index]
            if (isActionGenitive(pada)) return Phrase(pada as SubantaPada, modifiers.reversed())
            if (isHead(pada) || !agrees(pada, head)) break
            modifiers += pada
        }
        return Phrase(null, modifiers.reversed())
    }

    fun ambiguous(message: String, padas: List<Pada>): Nothing {
        val spans = padas.mapNotNull { (it as? SourceLocatedNode)?.sourceSpan }
        throw PvmSemanticException(ExecutionDiagnostic(
            code = CaseFormConstruction.AMBIGUOUS_ATTACHMENT,
            message = message,
            span = spans.takeIf { it.isNotEmpty() }?.let {
                DocumentSourceSpan(it.minOf { s -> s.start }, it.maxOf { s -> s.endExclusive })
            },
            offendingText = padas.joinToString(" ") { it.sourceText },
        ))
    }
}
