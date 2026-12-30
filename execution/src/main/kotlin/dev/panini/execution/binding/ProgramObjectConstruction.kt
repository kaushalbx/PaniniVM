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
import dev.panini.vyakaranam.ast.Vikarana

/** A declared PVM instruction construes its accusative operands as requested objects. */
internal object ProgramObjectConstruction {
    fun infer(sentence: AkhyataVakya, dhatu: Dhatu?, frame: KriyaFrame): Map<Int, Set<SemanticRelation>> {
        val head = sentence.tinganta
        if (dhatu == null || head.lakara !in setOf(Lakara.LOT, Lakara.LING, Lakara.LAT) + dev.panini.execution.DispositionResolver.PAST_LAKARAS || head.isKarmani ||
            head.upasargaIdentities.any { it == null } || head.dhatu.sanadiAffixes.any { it == null }) return emptyMap()
        val features = GrammaticalFeatures(head.upasargas.toSet(), head.dhatu.sanadiPratyayas.toSet(), lakara = head.lakara)
        if (dhatu.operations.none { operation -> operation.trigger.matches(features) &&
                (operation.signature.requirements.any { it.karaka == Karaka.KARMAN } ||
                    Karaka.KARMAN in operation.signature.optionalKarakas) }) return emptyMap()
        val objects = frame.nominalRelations?.nominalPadas.orEmpty().mapIndexedNotNull { index, nominal ->
            val relation = frame.relations.singleOrNull { it.participant.pada === nominal.pada }
                ?: return@mapIndexedNotNull null
            val unresolved = relation.resolution as? FrameKarakaResolution.Unassigned
            if (unresolved?.candidates != setOf(Karaka.KARMAN) || relation.alternatives.isNotEmpty() ||
                nominal.supCandidates.isEmpty() || nominal.supCandidates.any { it.vibhakti != Vibhakti.DVITIYA } ||
                VoiceRoleConstruction.isAgreeingParticiple(nominal) ||
                // मासं व्याकरणं पठति: beside its own object, a stretch of time is no second one (2.3.5).
                head.lakara != Lakara.LOT && nominal.pada.sourceText.substringBefore("+").trim() in VoiceRoleConstruction.timeWords &&
                    frame.nominalRelations?.nominalPadas.orEmpty().any { other -> other !== nominal && other.supCandidates.isNotEmpty() && other.supCandidates.all { it.vibhakti == Vibhakti.DVITIYA } } ||
                nominal.lexicalEntry?.semanticRelations.orEmpty().any { it != SemanticRelation.DESIRED_OBJECT })
                return@mapIndexedNotNull null
            // अक्षान् दीव्यति: the operand of दिव् is the selected means named object by 1.4.43.
            index to setOf(if (head.dhatu.mulaDhatu in setOf("दिव्", "दिवु")) SemanticRelation.INSTRUMENT else SemanticRelation.DESIRED_OBJECT)
        }.toMap()
        // अजां नयति ग्रामम्: both accusatives of a 1.4.51 root are operands, but one is the akathita object. They stay binding
        // and keep the commentary order that VoiceRoleConstruction gives non-executable roots, so only the sub-role changes.
        if (objects.size != 2 || objects.values.any { it != setOf(SemanticRelation.DESIRED_OBJECT) }) return objects
        val (first, second) = objects.keys.sorted()
        return when (dhatu.id) {
            in dev.panini.analysis.KarakaDhatuDomains.dvikarmakaPrimaryExpressing ->
                mapOf(first to setOf(SemanticRelation.DESIRED_OBJECT), second to setOf(SemanticRelation.SECONDARY_OBJECT))
            in dev.panini.analysis.KarakaDhatuDomains.dvikarmakaSecondaryExpressing ->
                mapOf(first to setOf(SemanticRelation.SECONDARY_OBJECT), second to setOf(SemanticRelation.DESIRED_OBJECT))
            else -> objects
        }
    }
}
