package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.core.TingAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.ItProcessingPhase
import dev.panini.derivation.NonOperativeUpadeshaFunction
import dev.panini.derivation.NonOperativeUpadeshaSegment
import dev.panini.derivation.TermKind
import dev.panini.derivation.isAshirling
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 3.4.107 सुट् तिथोः: the त् and थ् of a liṅ tiṅ take the augment सुट्: भू+यास्+स्+त् → भूयात् (8.2.29),
 * भूयास्ताम् (8.2.26), एधिषीष्ट, एधिषीयास्ताम्. In vidhiliṅ the same स् is lost by 7.2.79, so only āśīrliṅ keeps a trace of it.
 */
object SutTithohSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.4.107",
    text = "सुट् तिथोः",
    hindiExplanation = "लिङ् के तकार और थकार को सुट् आगम होता है।",
    type = SutraType.NITYA,
    chapter = 3,
    pada = 4,
    optional = false,
    kramaValue = 340107,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        if (!context.effectiveContext.isAshirling || context.terms.any { it.id == "lin-sut" }) return false
        if (context.terms.any { it.itProcessingPending }) return false
        val ting = context.terms.lastOrNull() ?: return false
        if (ting.sourceTingAffix == null && TingAffix.entries.none { it.upadesha == ting.upadesha }) return false
        // Wait for the tiṅ substitutions (3.4.100–101) to settle its initial.
        if (ting.upadesha in setOf("तस्", "थस्", "थ") && ting.varnas.lastOrNull() == Vyanjana.SA) return false
        if (medial(ting)) return context.terms.any { it.id == "siyut" && !it.itProcessingPending } && sutra !in context.appliedSutras
        return ting.varnas.firstOrNull() in setOf(Vyanjana.TA, Vyanjana.THA) &&
            context.terms.any { it.id == "yasut" || it.id == "siyut" }
    }

    /** In आताम् and आथाम् the त् or थ् stands inside the ending: कृषीयास्ताम्, कृषीयास्थाम्. */
    private fun medial(ting: DerivationTerm) = ting.upadesha in setOf("आताम्", "आथाम्") && ting.varnas.getOrNull(1) in setOf(Vyanjana.TA, Vyanjana.THA)

    override fun apply(context: DerivationState): DerivationChange {
        val ting = context.terms.last()
        if (medial(ting)) return DerivationChange(context.replaceTermVarna(ting.id, 0, listOf(ting.varnas.first(), Vyanjana.SA), sutra),
            "3.4.107 adds सुट् before the त्/थ् inside ${ting.upadesha}.")
        // ṭit, so 1.1.46 places it at the start of the ending: स्त् is then not apṛkta (6.1.68).
        val sut = DerivationTerm("lin-sut", "स्ट्", TermKind.AGAMA, upadesha = "सुट्", createdBySutra = sutra,
            nonOperativeUpadeshaSegments = listOf(NonOperativeUpadeshaSegment(1, 2, "ु", NonOperativeUpadeshaFunction.UCCARANARTHA)),
            augmentTargetId = ting.id, mergeIntoAugmentTarget = false,
            itProcessingPhase = ItProcessingPhase.RAW_UPADESHA)
        return DerivationChange(
            context.copy(terms = context.terms.dropLast(1) + sut + context.terms.last()),
            "3.4.107 adds सुट् before the त्/थ् of the liṅ ending.",
        )
    }
}
