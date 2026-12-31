package dev.panini.execution

import dev.panini.analysis.FrameKarakaResolution
import dev.panini.core.Karaka
import dev.panini.core.Lakara
import dev.panini.core.Vibhakti
import dev.panini.execution.binding.VyakaranamExecutionAdapter
import dev.panini.vyakaranam.ast.AkhyataVakya
import dev.panini.vyakaranam.ast.SourceCorrection
import dev.panini.vyakaranam.ast.SubantaPada

/**
 * नौभिः वस्त्राणि आनीयन्ताम्: in the passive the doer and the means both stand in the instrumental (2.3.18), and which of the two is meant is for the speaker
 * to say (1.4.42, 1.4.54). Where the words leave it open the sentence is named, with the two ways to close it: नौभिः करणैः, नौभिः कर्तृभिः.
 */
internal object OpenRoles {
    const val CODE = "ROLE_LEFT_OPEN"

    private val both = setOf(Karaka.KARTR, Karaka.KARANA)

    fun analyze(source: String, statements: List<PvmScriptStatement>): List<PrakriyaDiagnostic> {
        val procedures = statements.filterIsInstance<PvmScriptStatement.PrakriyaDefinition>()
        val sentences = statements.filterIsInstance<PvmScriptStatement.Sentence>() + procedures.flatMap { it.body }
        return sentences.mapNotNull { it.ukti }.filter { ukti -> ukti.grammaticalVakyas().any(::isOpenable) }
            .flatMap { ukti -> runCatching { VyakaranamExecutionAdapter.analyzeAsWritten(ukti) }.getOrNull()?.frames.orEmpty() }
            .filter { isOpenable(it.vakya) }.flatMap { frame ->
                frame.relations.filter { relation ->
                    relation.participant.supCandidates.isNotEmpty() && relation.participant.supCandidates.all { it.vibhakti == Vibhakti.TRTIYA } &&
                        when (val resolution = relation.resolution) {
                            is FrameKarakaResolution.Unassigned -> resolution.candidates.containsAll(both)
                            is FrameKarakaResolution.Ambiguous -> resolution.candidates.containsAll(both)
                            else -> false
                        }
                }.mapNotNull { it.participant.pada as? SubantaPada }
            }.mapNotNull { pada -> diagnostic(source, pada) }.distinctBy { it.offset }
    }

    /** A passive sentence. The passive of कृ in लोट् is how a procedure is called, and its instrumental is then the name: गणनेन क्रियताम्. */
    private fun isOpenable(vakya: dev.panini.vyakaranam.ast.Vakya): Boolean = (vakya as? AkhyataVakya)?.tinganta?.let {
        it.isKarmani && !(it.lakara == Lakara.LOT && it.dhatu.mulaDhatu in setOf("डुकृञ्", "कृ")) } == true

    private fun diagnostic(source: String, pada: SubantaPada): PrakriyaDiagnostic? {
        val span = pada.sourceSpan ?: return null
        val said = source.substring(span.start, span.endExclusive)
        val ending = said.substringAfterLast('+', "").trim().ifEmpty { return null }
        return PrakriyaDiagnostic(span.start, span.endExclusive - span.start,
            "कर्ता वा करणं वा इति न निश्चितम्। (The word may be the one who acts or the means; say which with कर्तृ or करण after it.)",
            PrakriyaDiagnosticSeverity.WARNING, code = CODE, offendingText = said,
            corrections = listOf(
                SourceCorrection(span, "$said करण + $ending", "It is the means: add करण + $ending"),
                SourceCorrection(span, "$said कर्तृ + $ending", "It is the one who acts: add कर्तृ + $ending"),
            ))
    }
}
