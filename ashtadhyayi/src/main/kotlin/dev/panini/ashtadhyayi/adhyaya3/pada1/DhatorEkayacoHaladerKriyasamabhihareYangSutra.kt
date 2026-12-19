package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationalMeaning
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * Sūtra 3.1.22 धातोरेकाचो हलआदेः क्रियासमभिहारे यङ्.
 * Prescribes yaṅ frequentative affix for monosyllabic consonant-beginning roots in repetition/intensity sense.
 */
object DhatorEkayacoHaladerKriyasamabhihareYangSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.22", text = "धातोरेकाचो हलआदेः क्रियासमभिहारे यङ्",
    hindiExplanation = "क्रिया की पौनःपुन्य (बार-बार होना) या भृश (अतिशयता) अर्थ में एकाच् तथा हलादि धातु से 'यङ्' प्रत्यय होता है।",
    type = SutraType.NITYA, chapter = 3, pada = 1, optional = false, kramaValue = 310022,
    role = SutraRole.Vidhi, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION,
    blocks = setOf("3.1.25", "3.1.68", "3.1.69", "3.1.73", "3.1.77", "3.1.78", "3.1.79", "3.1.81"),
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean =
        ("यङ्" in context.effectiveContext.requestedSanadi ||
            (context.effectiveContext.rupa.lakara == null && context.effectiveContext.requestedMeaning == DerivationalMeaning.BHAVA)) &&
        context.allEffectiveTerms.none { it.upadesha == "यङ्" } && ekajHaladi(context)

    /** धातोरेकाचो हलादेः: the root begins with a consonant and has one vowel (इख्, अत् take no यङ्). */
    private fun ekajHaladi(context: DerivationState): Boolean {
        val root = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return false
        return root.varnas.firstOrNull() is dev.panini.shiksha.Vyanjana && root.varnas.count { it is dev.panini.shiksha.Svara } == 1
    }

    override fun apply(context: DerivationState): DerivationChange {
        val yang = DerivationTerm("yang", "यङ्", TermKind.PRATYAYA, upadesha = "यङ्", createdBySutra = number, itProcessingPhase = dev.panini.derivation.ItProcessingPhase.RAW_UPADESHA)
        val introduced = if (context.terms.lastOrNull()?.kind == TermKind.PRATYAYA) context.insertBeforeTingOrLingAugment(yang) else context.addTerm(yang)
        return DerivationChange(
            state = introduced.copy(stage = context.stage),
            explanation = "3.1.22 prescribes यङ् frequentative affix.",
        )
    }
}
