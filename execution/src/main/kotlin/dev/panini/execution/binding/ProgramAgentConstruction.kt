package dev.panini.execution.binding

import dev.panini.vyakaranam.ast.isRecognizedStriAffix
import dev.panini.analysis.FrameKarakaResolution
import dev.panini.analysis.KriyaFrame
import dev.panini.analysis.SemanticRelation
import dev.panini.core.Karaka
import dev.panini.core.Lakara
import dev.panini.core.SanadiAffix
import dev.panini.core.Vibhakti
import dev.panini.dhatupatha.Dhatu
import dev.panini.execution.GrammaticalFeatures
import dev.panini.vyakaranam.ast.AkhyataVakya
import dev.panini.vyakaranam.ast.Vikarana

/** PVM's written nominative executor/initiator of a registered active instruction. */
internal object ProgramAgentConstruction {
    /** Vārttika पदसामानाधिकरण्ये on 2.3.46: a nominative in apposition takes prathamā with no kāraka. */
    private fun appositive(index: Int, nominal: dev.panini.analysis.SubantaAnalysis, relation: dev.panini.analysis.KarakaRelation) =
        (index to setOf(SemanticRelation.BARE_NOMINAL_MEANING)).takeIf {
            relation.resolution is FrameKarakaResolution.Unassigned && nominal.supCandidates.isNotEmpty() &&
                nominal.supCandidates.all { it.vibhakti == Vibhakti.PRATHAMA } }

    fun infer(sentence: AkhyataVakya, dhatu: Dhatu?, frame: KriyaFrame, declared: Boolean = false): Map<Int, Set<SemanticRelation>> {
        val head = sentence.tinganta
        if (dhatu == null || head.lakara !in setOf(Lakara.LOT, Lakara.LING, Lakara.LAT) + dev.panini.execution.DispositionResolver.PAST_LAKARAS || head.isKarmani ||
            head.upasargaIdentities.any { it == null } || head.dhatu.sanadiAffixes.any { it == null }) return emptyMap()
        val features = GrammaticalFeatures(head.upasargas.toSet(), head.dhatu.sanadiPratyayas.toSet(), lakara = head.lakara)
        if (dhatu.operations.none { it.trigger.matches(features) }) return emptyMap()
        val meaning = if (SanadiAffix.NIC in head.dhatu.sanadiAffixes) SemanticRelation.PROMPTER_CAUSE
            else SemanticRelation.INDEPENDENT_AGENT
        // A copular comparison predicate is not an agent; its subject remains one.
        val copular = head.dhatu.mulaDhatu in setOf("अस्", "असँ") || head.dhatu.mulaDhatu in setOf("भू", "भूँ") &&
            head.upasargas.isEmpty() && head.dhatu.sanadiAffixes.isEmpty()
        val predicateStems = setOf("सम", "समान", "तुल्य", "सदृश", "न्यून", "अधिक")
        val written = sentence.padas
        val namedDeclarations = written.indices.filter { written[it].let { p -> p is dev.panini.vyakaranam.ast.AvyayaPada && p.form == "नाम" } }
            .mapNotNull { written.getOrNull(it - 1) }
        // न्यूनतमः is no predicate: तमप् makes it the member chosen, which can be a subject.
        fun stemOf(n: dev.panini.analysis.SubantaAnalysis) = ((n.pada as? dev.panini.vyakaranam.ast.SubantaPada)?.pratipadika
            as? dev.panini.vyakaranam.ast.MulaPratipadika)?.takeIf { it.vikaras.all { v -> v.isRecognizedStriAffix } }?.text
        val allNominals = frame.nominalRelations?.nominalPadas.orEmpty()
        // रामायणस्य आदिः: आदि or अन्त governing a genitive is what is said of the other nominative, wherever it stands.
        val hasGenitive = allNominals.any { n -> n.supCandidates.isNotEmpty() && n.supCandidates.all { it.vibhakti == Vibhakti.SASTHI } }
        fun isPredicate(n: dev.panini.analysis.SubantaAnalysis) = stemOf(n) in predicateStems ||
            (copular && hasGenitive && stemOf(n) in setOf("आदि", "अन्त"))
        // असौ पुरुषः धनिकः अस्ति, चत्वारः पुत्राः भवन्ति: what describes a noun beside it is not the subject.
        val describing = VoiceRoleConstruction.describers(sentence, allNominals).map { allNominals[it].pada }
        val nominatives = allNominals.filterIndexed { at, n -> describing.none { it === n.pada } &&
            namedDeclarations.none { it === n.pada } && n.supCandidates.isNotEmpty() &&
                // अपवादः प्रक्रिया: the kind qualifies the procedure, which is the subject.
                n.supCandidates.all { it.vibhakti == Vibhakti.PRATHAMA } && !isPredicate(n) && !(declared && allNominals.getOrNull(at + 1)?.pada?.sourceText?.replace(" ", "") == "प्रक्रिया+सुँ") }
        // The known thing is stated before what is said of it, so the first nominative is the subject.
        val firstNominative = nominatives.firstOrNull()
        val valueDeclaration = frame.nominalRelations?.nominalPadas.orEmpty().none { n -> isPredicate(n) }
        return frame.nominalRelations?.nominalPadas.orEmpty().mapIndexedNotNull { index, nominal ->
            val relation = frame.relations.singleOrNull { it.participant.pada === nominal.pada }
                ?: return@mapIndexedNotNull null
            if (namedDeclarations.any { it === nominal.pada }) return@mapIndexedNotNull appositive(index, nominal, relation)
            if (describing.any { it === nominal.pada }) return@mapIndexedNotNull appositive(index, nominal, relation)
            // The stated subject precedes its predicate in a value declaration.
            if (copular && valueDeclaration && firstNominative != null && nominal !== firstNominative) return@mapIndexedNotNull appositive(index, nominal, relation)
            if (copular && isPredicate(nominal)) return@mapIndexedNotNull appositive(index, nominal, relation)
            val unresolved = relation.resolution as? FrameKarakaResolution.Unassigned
            if (unresolved?.candidates != setOf(Karaka.KARTR) || relation.alternatives.isNotEmpty() ||
                nominal.supCandidates.isEmpty() || nominal.supCandidates.any { it.vibhakti != Vibhakti.PRATHAMA } ||
                nominal.lexicalEntry?.semanticRelations.orEmpty().any { it != meaning }) return@mapIndexedNotNull null
            index to setOf(meaning)
        }.toMap()
    }
}
