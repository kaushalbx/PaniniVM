package dev.panini.execution

import dev.panini.core.KrtAffix
import dev.panini.core.SanadiAffix
import dev.panini.core.SupAffix
import dev.panini.core.Vibhakti
import dev.panini.execution.binding.CanonicalDhatuIdentity
import dev.panini.execution.binding.canonicalDhatuIdentity
import dev.panini.vyakaranam.ast.*

/** Shares prior-action ordering between interpreter binding and compiler lowering.
 * Source avyaya derivations remain intact. Finite heads below are internal binding
 * projections, not new source sentences or claims about the nonfinite word's tense.
 */
object PriorActionLowering {
    data class Diagnostic(
        override val code: String,
        override val message: String,
        override val span: DocumentSourceSpan?,
        override val offendingText: String,
    ) : SemanticDiagnostic<String>

    sealed interface Analysis {
        data object NotPriorAction : Analysis
        data class Resolved(val sequence: Sequence) : Analysis
        data class Invalid(val diagnostic: Diagnostic) : Analysis
    }

    private class InvalidPriorAction(val code: String, message: String) : IllegalArgumentException(message)

    fun lower(root: ProgramNode): ProgramNode = object : ProgramNodeTransformer() {
        override fun visitInvocation(node: Invocation): ProgramNode = expand(node) ?: node
    }.transform(root)

    fun analyze(node: Invocation): Analysis = try {
        expandInternal(node)?.let(Analysis::Resolved) ?: Analysis.NotPriorAction
    } catch (error: InvalidPriorAction) {
        Analysis.Invalid(Diagnostic(error.code, error.message.orEmpty(), node.relationSpan(), node.sourceText))
    }

    fun expand(node: Invocation): Sequence? = when (val analysis = analyze(node)) {
        Analysis.NotPriorAction -> null
        is Analysis.Resolved -> analysis.sequence
        is Analysis.Invalid -> throw PvmSemanticException(ExecutionDiagnostic.from(analysis.diagnostic))
    }

    private fun expandInternal(node: Invocation): Sequence? {
        val sentence = node.vakya as? AkhyataVakya ?: return null
        if (sentence.tinganta.priorAction != null || sentence.padas.none {
            ((it as? AvyayaPada)?.derivation as? AvyayaKridantaDerivation)?.krtAffix in setOf(KrtAffix.KTVA, KrtAffix.LYAP)
        }) return null
        // Execution's established range-exclusion interpretation is distinct
        // from the ordinary prior-action operation chain.
        val specialized = NaturalSemanticNormalizer.normalize(node)
        if (specialized is NaturalSemanticNormalizer.Operation.RangeChoice && specialized.usesExclusionAbsolutive) return null
        val sequence = when (val structure = PriorActionStructure.analyze(node, shareOmittedAgents = true)) {
            PriorActionStructure.Analysis.NotPriorAction -> return null
            is PriorActionStructure.Analysis.Invalid -> throw InvalidPriorAction(structure.diagnostic.code, structure.diagnostic.message)
            is PriorActionStructure.Analysis.Resolved -> structure.sequence
        }
        val statements = withExclusionsInChoices(sentence, sequence).statements.mapIndexed { index, statement ->
            val invocation = statement as Invocation
            val clause = invocation.vakya as AkhyataVakya
            val head = clause.tinganta
            val passive = head.vikarana == Vikarana.YAK
            // In a passive clause the nominative is the patient, so it is the object a completion would supply.
            val subjects = if (passive) emptyList() else PriorActionStructure.nominatives(clause.padas)
            val writtenPatient = passive && PriorActionStructure.nominatives(clause.padas).isNotEmpty()
            // This discourse completion is execution-only. Grammar frames keep
            // the written operands and do not invent a phala participant.
            val omittedDisplayObject = index > 0 && !writtenPatient && head.canonicalDhatuIdentity() == CanonicalDhatuIdentity.MUDR &&
                clause.padas.all { it is TingantaPada || it is AvyayaPada || it in subjects }
            // दत्तसूच्याः मूल्यं गृहीत्वा अङ्के स्थापय: the result of the prior action is what is placed.
            val omittedPlacedObject = index > 0 && !writtenPatient && head.canonicalDhatuIdentity() == CanonicalDhatuIdentity.STHA &&
                SanadiAffix.NIC in head.dhatu.sanadiAffixes &&
                clause.padas.any { it is SubantaPada && SupAffix.candidates(it.sup.text).any { sup ->
                    sup.vibhakti == Vibhakti.SAPTAMI } } &&
                clause.padas.none { it is SamuccitaSubanta || it is SupBearingPada && it !in subjects && SupAffix.candidates(it.sup.text).any { sup ->
                    sup.vibhakti == Vibhakti.DVITIYA } }
            val completed = if (!omittedDisplayObject && !omittedPlacedObject) invocation else invocation.copy(vakya = clause.copy(
                padas = clause.padas.filterNot { it === head } + SubantaPada(
                    "", MulaPratipadika("फल", "फल"), if (passive) SupPratyaya("सुँ", "सुँ") else SupPratyaya("अम्", "अम्")) + head))
            when (val member = CollectionMemberMorphology.analyze(completed)) {
                CollectionMemberMorphology.Analysis.Valid -> Unit
                is CollectionMemberMorphology.Analysis.Invalid ->
                    throw InvalidPriorAction(member.diagnostic.code, member.diagnostic.message)
            }
            completed
        }
        return withExclusionsInChoices(sentence, sequence).copy(statements = statements)
    }

    /** क्रमं वर्जयित्वा चित्वा …: an exclusion before a choice qualifies that choice; it is not a subtraction. */
    private fun withExclusionsInChoices(sentence: AkhyataVakya, sequence: Sequence): Sequence {
        val exclusion = sentence.padas.filterIsInstance<AvyayaPada>().firstOrNull { avyaya ->
            val derivation = avyaya.derivation as? AvyayaKridantaDerivation
            derivation?.krtAffix == KrtAffix.KTVA && derivation.dhatu.canonicalDhatuIdentity() == CanonicalDhatuIdentity.VRJ
        } ?: return sequence
        val statements = sequence.statements.toMutableList()
        val connectors = sequence.connectors.toMutableList()
        var index = 0
        while (index < statements.size - 1) {
            val excluding = (statements[index] as? Invocation)?.vakya as? AkhyataVakya
            val choosing = statements[index + 1] as? Invocation
            val choice = choosing?.vakya as? AkhyataVakya
            if (excluding?.tinganta?.canonicalDhatuIdentity() == CanonicalDhatuIdentity.VRJ &&
                choice?.tinganta?.canonicalDhatuIdentity() == CanonicalDhatuIdentity.CHI) {
                val merged = choice.copy(padas = excluding.padas.filterNot { it === excluding.tinganta } + exclusion + choice.padas)
                statements[index] = choosing.copy(vakya = merged)
                statements.removeAt(index + 1)
                if (index < connectors.size) connectors.removeAt(index)
            }
            index++
        }
        return if (statements.size == sequence.statements.size) sequence
        else sequence.copy(statements = statements, connectors = connectors)
    }
}
