package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.core.ItMarker
import dev.panini.core.TingAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.ItProcessingPhase
import dev.panini.derivation.TermKind
import dev.panini.derivation.NonOperativeUpadeshaFunction
import dev.panini.derivation.NonOperativeUpadeshaSegment
import dev.panini.derivation.isAshirling
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 3.4.104 किदाशिषि: in āśīrliṅ the यासुट् of 3.4.103 is kit (not ṅit), so 1.1.5 still bars guṇa, and the kit-
 * conditioned rules apply: भूयात्, चीयात् (7.4.25), क्रियात् (7.4.28), इज्यात् (6.1.15), देयात् (6.4.67).
 */
object KidAshishiSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.4.104", text = "किदाशिषि",
    hindiExplanation = "आशीर्लिङ् में यासुट् कित् होता है।",
    type = SutraType.ATIDESHA, chapter = 3, pada = 4, optional = false, kramaValue = 340104,
    role = SutraRole.Atidesha, action = SutraAction.SAMJNA, scope = SutraScope.PRATYAYA,
), DerivationSutra {
    private fun yasut(context: DerivationState): DerivationTerm? =
        if (!context.effectiveContext.isAshirling) null
        else context.terms.firstOrNull { it.id == "yasut" && ItMarker.KIT !in it.itMarkers }

    override fun matches(context: DerivationState) = yasut(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val term = requireNotNull(yasut(context))
        return DerivationChange(
            context.replaceTerm(term.id, term.copy(itMarkers = term.itMarkers - ItMarker.NGIT + ItMarker.KIT,
                establishedBySutras = term.establishedBySutras + sutra)),
            "3.4.104 makes यासुट् kit in āśīrliṅ.",
        )
    }
}

/**
 * 3.4.107 सुट् तिथोः: the त् and थ् of a liṅ tiṅ take the augment सुट्: भू+यास्+स्+त् → भूयात् (8.2.29),
 * भूयास्ताम् (8.2.26), एधिषीष्ट. In vidhiliṅ the same स् is lost by 7.2.79, so only āśīrliṅ keeps a trace of it.
 */
object SutTithohSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.4.107", text = "सुट् तिथोः",
    hindiExplanation = "लिङ् के तकार और थकार को सुट् आगम होता है।",
    type = SutraType.NITYA, chapter = 3, pada = 4, optional = false, kramaValue = 340107,
    role = SutraRole.Vidhi, action = SutraAction.AGAMA, scope = SutraScope.PRATYAYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        if (!context.effectiveContext.isAshirling || context.terms.any { it.id == "lin-sut" }) return false
        if (context.terms.any { it.itProcessingPending }) return false
        val ting = context.terms.lastOrNull() ?: return false
        if (ting.sourceTingAffix == null && TingAffix.entries.none { it.upadesha == ting.upadesha }) return false
        // Wait for the tiṅ substitutions (3.4.100–101) to settle its initial.
        if (ting.upadesha in setOf("तस्", "थस्", "थ") && ting.varnas.lastOrNull() == Vyanjana.SA) return false
        return ting.varnas.firstOrNull() in setOf(Vyanjana.TA, Vyanjana.THA) &&
            context.terms.any { it.id == "yasut" || it.id == "siyut" }
    }

    override fun apply(context: DerivationState): DerivationChange {
        val ting = context.terms.last()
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
