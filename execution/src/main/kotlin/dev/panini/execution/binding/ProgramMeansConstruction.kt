package dev.panini.execution.binding

import dev.panini.analysis.FrameKarakaResolution
import dev.panini.analysis.KriyaFrame
import dev.panini.analysis.SemanticRelation
import dev.panini.core.Karaka
import dev.panini.core.Lakara
import dev.panini.core.Vibhakti
import dev.panini.dhatupatha.Dhatu
import dev.panini.execution.GrammaticalFeatures
import dev.panini.vyakaranam.ast.AkhyataVakya
import dev.panini.vyakaranam.ast.KridantaPratipadika
import dev.panini.vyakaranam.ast.MulaPratipadika
import dev.panini.vyakaranam.ast.Pada
import dev.panini.vyakaranam.ast.SubantaPada
import dev.panini.vyakaranam.ast.TingantaPada

/**
 * PVM's declared imperative operand construction, not a general Sanskrit inference.
 * A registered instruction with a means slot, a proven object, and one otherwise
 * unassigned instrumental explicitly requests using that operand. No operation
 * is selected and no runtime payload is inspected to manufacture a kāraka.
 *
 * In the passive the instrumental may be the kartā or the karaṇa (2.3.18), as the speaker intends (1.4.42, 1.4.54). The
 * instruction that declares a means states the intention: सूची विधिना अनुक्रम्यताम्. A person (मया, त्वया) or a doer noun
 * (कारकेण) stays the kartā. A causative leaves the same choice open between the one made to act and the means: सूचीं विधिना अनुक्रमय.
 */
internal object ProgramMeansConstruction {
    fun infer(sentence: AkhyataVakya, dhatu: Dhatu?, frame: KriyaFrame): Map<Int, Set<SemanticRelation>> {
        val head = sentence.tinganta
        if (dhatu == null || head.lakara !in setOf(Lakara.LOT, Lakara.LING) + dev.panini.execution.DispositionResolver.PAST_LAKARAS ||
            head.priorAction != null || head.upasargaIdentities.any { it == null } ||
            head.dhatu.sanadiAffixes.any { it == null }) return emptyMap()
        val causative = dev.panini.core.SanadiAffix.NIC in head.dhatu.sanadiAffixes
        if (!(declaresMeans(head, dhatu) || head.isKarmani && dev.panini.execution.NaturalUpdate.growsBy(head)) || frame.relations.none {
                (it.resolution as? FrameKarakaResolution.Resolved)?.karaka == Karaka.KARMAN &&
                    it.evidence.any { proof -> proof.sutra.startsWith("1.4.") } ||
                    // The nominative of a passive is what the verb expresses, its object (3.4.69); the accusative of a causative
                    // is its object, whether as the thing sought or as the one made to act (1.4.49, 1.4.52).
                    (head.isKarmani || causative) && it.participant.supCandidates.isNotEmpty() && it.participant.supCandidates.all { sup ->
                        sup.vibhakti == if (head.isKarmani) Vibhakti.PRATHAMA else Vibhakti.DVITIYA }
            }) return emptyMap()
        val operand = frame.relations.filter { relation ->
            val resolution = relation.resolution
            val open = when (resolution) {
                is FrameKarakaResolution.Unassigned -> resolution.candidates
                is FrameKarakaResolution.Ambiguous -> resolution.candidates
                else -> null
            }
            (resolution is FrameKarakaResolution.Unassigned && open == setOf(Karaka.KARANA) || (head.isKarmani || causative) && !namesDoer(relation.participant.pada) &&
                (open == setOf(Karaka.KARTR, Karaka.KARANA) || (resolution as? FrameKarakaResolution.Resolved)?.karaka == Karaka.KARTR)) &&
                relation.alternatives.isEmpty() &&
                relation.participant.supCandidates.all { it.vibhakti == Vibhakti.TRTIYA } &&
                relation.participant.lexicalEntry?.semanticRelations.orEmpty().all { it == SemanticRelation.INSTRUMENT }
        }.singleOrNull()?.participant?.pada ?: return emptyMap()
        val index = frame.nominalRelations?.nominalPadas.orEmpty().indexOfFirst { it.pada === operand }
        return if (index < 0) emptyMap() else mapOf(index to setOf(SemanticRelation.INSTRUMENT))
    }

    private fun declaresMeans(head: TingantaPada, dhatu: Dhatu): Boolean {
        val features = GrammaticalFeatures(head.upasargas.toSet(), head.dhatu.sanadiPratyayas.toSet(), lakara = head.lakara)
        return dhatu.operations.any { operation ->
            operation.trigger.matches(features) && (operation.signature.requirements.any { it.karaka == Karaka.KARANA } ||
                Karaka.KARANA in operation.signature.optionalKarakas)
        }
    }

    /** Whether [head] is an instruction, or the report of one, that has a means. */
    fun takesMeans(head: TingantaPada, dhatu: Dhatu): Boolean =
        head.lakara in setOf(Lakara.LOT, Lakara.LING) + dev.panini.execution.DispositionResolver.PAST_LAKARAS &&
            (declaresMeans(head, dhatu) || dev.panini.execution.NaturalUpdate.growsBy(head))

    fun namesDoer(pada: Pada): Boolean = when (val stem = (pada as? SubantaPada)?.pratipadika) {
        is MulaPratipadika -> stem.text in setOf("अस्मद्", "युष्मद्")
        is KridantaPratipadika -> stem.krtPratyaya in setOf("ण्वुल्", "तृच्")
        else -> false
    }
}
