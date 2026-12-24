package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.shiksha.Samjna
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 3.3.126 ईषद्दुःसुषु कृच्छ्राकृच्छ्रार्थेषु खल्: with ईषत्, दुस् or सु before it, meaning hard or easy, a root takes खल्: ईषत्करः, दुष्करः, सुकरः (Kāśikā).
 * The upapada is सु or दुस् as the upasarga of the request, or, outside an inner upasarga or as ईषत्, stated as `KHAL_UPAPADA`.
 */
object IshadduhsushuKhalSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.3.126",
    text = "ईषद्दुःसुषु कृच्छ्राकृच्छ्रार्थेषु खल्",
    hindiExplanation = "ईषत्, दुस् और सु उपपद हों तो कठिन या सरल अर्थ में धातु से खल् प्रत्यय होता है: सुकरः, दुष्करः, सुलभः।",
    type = SutraType.NITYA,
    chapter = 3,
    pada = 3,
    optional = false,
    kramaValue = 330126,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    private val upapadas = setOf("सु", "दुस्", "दुर्")

    override fun matches(context: DerivationState): Boolean {
        if (context.stage != DerivationStage.INITIAL && context.stage != DerivationStage.PRATYAYA_SELECTED) return false
        if (context.samjnas.none { it.samjna == Samjna.KHAL }) return false
        val written = context.terms.any { term -> term.upadesha in upapadas && context.samjnas.any { it.targetId == term.id && it.samjna == Samjna.UPASARGA } }
        if (!written && DerivationalEnvironment.KHAL_UPAPADA !in context.effectiveContext.environments) return false
        return context.terms.none { it.kind == TermKind.PRATYAYA && !SanadiAffixes.contains(it.upadesha) }
    }

    override fun apply(context: DerivationState): DerivationChange {
        val khal = DerivationTerm(id = "khal_pratyaya", surface = "खल्", kind = TermKind.PRATYAYA, upadesha = "खल्", createdBySutra = sutra,
            itProcessingPhase = ItProcessingPhase.RAW_UPADESHA)
        return DerivationChange(context.copy(terms = context.terms + khal, stage = DerivationStage.PRATYAYA_SELECTED), "3.3.126 introduces खल् (अ).")
    }
}
