package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.areNumeralMembers
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.derivation.isSvadiAffix
import dev.panini.derivation.substituteFinalVarnaWithRutva
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.toVarnas
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

object SasajusoRuhSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.66",
    text = "ससजुषो रुः",
    hindiExplanation = "पदान्त स् तथा सजुष् के अन्तिम ष् के स्थान पर रुँ आदेश होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820066,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = dev.panini.sutra.SutraStage.RUTVA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val eligibleStage = context.stage == DerivationStage.IT_PROCESSED ||
            context.stage == DerivationStage.PADA_FORMED ||
            context.stage == DerivationStage.FINAL
        if (!eligibleStage) return false
        // 8.2.73 and 8.2.74 are its apavādas for a root's स् before a dropped तिप् or सिप्: अचकात्, अचकाः.
        if (context.tipyanasteh() != null || context.sipiDhatoh() != null) return false

        val internalIndex = internalPadaIndex(context)
        val target = context.terms.getOrNull(internalIndex.takeIf { it >= 0 } ?: context.terms.lastIndex) ?: return false
        if (target.itProcessingPhase != dev.panini.derivation.ItProcessingPhase.PROCESSED ||
            target.itDesignations.isNotEmpty() || target.deferredItDesignations.isNotEmpty()) return false
        // The stem in क्वसु (जगन्वस्) is a prātipadika, not yet a pada.
        if (target.establishedBySutras.contains("7.1.36")) return false
        if (target.upadesha in setOf("क्वसुँ", "ईयसुँन्") && target.kind == TermKind.PRATYAYA) return false
        // So too when a vowel sandhi has joined the affix to it: प्रेयस्, ज्यायस्, cited before any सुप्.
        if (context.effectiveContext.rupa.vibhakti == null && context.droppedTerms.any { it.upadesha == "ईयसुँन्" && it.mergedIntoTermId == target.id }) return false
        return target.varnas.lastOrNull() == Vyanjana.SA || target.varnas.takeLast(sajus.size) == sajus
    }

    override fun apply(context: DerivationState): DerivationChange {
        val internalIndex = internalPadaIndex(context)
        val target = context.terms[internalIndex.takeIf { it >= 0 } ?: context.terms.lastIndex]
        val source = if (target.varnas.takeLast(sajus.size) == sajus) Vyanjana.SSA else Vyanjana.SA
        // A long numeral may have त्रयस् more than once (त्रयोदशाधिक…त्रयोविंशति…); one application serves every such place.
        val others = if (internalIndex < 0) emptyList() else
            context.terms.zipWithNext().filter { (left, right) -> left.id != target.id && left.varnas.lastOrNull() == Vyanjana.SA && context.areNumeralMembers(left, right) }
        return DerivationChange(
            others.fold(context.substituteFinalVarnaWithRutva(target.id, number)) { state, (left, _) -> state.substituteFinalVarnaWithRutva(left.id, number) },
            "8.2.66 substitutes रुँ for पद-final ${source}्.",
        )
    }

    /** The word whose final स् this sūtra makes रुँ; 8.2.70, 8.2.71 and 8.2.72 give the same स् something else. Null when it does not apply. */
    internal fun target(context: DerivationState): DerivationTerm? =
        if (matches(context)) context.terms[internalPadaIndex(context).takeIf { it >= 0 } ?: context.terms.lastIndex] else null

    private fun internalPadaIndex(context: DerivationState): Int = context.terms.indices.firstOrNull { index ->
        if (index >= context.terms.lastIndex || context.terms[index].varnas.lastOrNull() != Vyanjana.SA) return@firstOrNull false
        val leftId = context.terms[index].id
        val rightId = context.terms[index + 1].id
        val bothPadas = context.terms.all { it.kind == TermKind.PRATIPADIKA } &&
            listOf(leftId, rightId).all { id -> context.samjnas.any { it.targetId == id && it.samjna == Samjna.PADA } }
        val bothSankhya = context.areNumeralMembers(context.terms[index], context.terms[index + 1])
        val internalSvadiPada = context.terms[index + 1].isSvadiAffix() &&
            context.samjnas.any { it.targetId == leftId && it.samjna == Samjna.PADA }
        // An upasarga is a pada, its सुप् dropped by 2.4.82 (1.4.14 with 1.1.62): निस् + गत gives निर्गत, दुस् + गत दुर्गत.
        // Only its own स्, not a root's that 6.1.87 has joined to it (प्रोष्य).
        val upasarga = context.samjnas.any { it.targetId == leftId && it.samjna == Samjna.UPASARGA } && context.terms[index].surface == context.terms[index].upadesha
        bothPadas || bothSankhya || internalSvadiPada || upasarga
    } ?: -1

    private val sajus: List<Varna> = listOf(Vyanjana.SA, Svara.A, Vyanjana.JA, Svara.U, Vyanjana.SSA)
}
