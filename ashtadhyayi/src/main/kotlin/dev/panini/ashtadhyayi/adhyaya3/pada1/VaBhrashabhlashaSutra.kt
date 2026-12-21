package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 3.1.70 वा भ्राशभ्लाशभ्रमुक्रमुक्लमुत्रसित्रुटिलषः: भ्राम्यति, भ्रमति; क्राम्यति, क्रामति; त्रस्यति, त्रसति; त्रुट्यति, त्रुटति (Kāśikā).
 * The form with the root's own vikaraṇa is given first; a दिवादि root has शप् as its other option.
 */
object VaBhrashabhlashaSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.70",
    text = "वा भ्राशभ्लाशभ्रमुक्रमुक्लमुत्रसित्रुटिलषः",
    hindiExplanation = "भ्राश्, भ्लाश्, भ्रम्, क्रम्, क्लम्, त्रस्, त्रुट् और लष् से विकल्प से श्यन् होता है: क्राम्यति, क्रामति।",
    type = SutraType.VIBHASHA,
    chapter = 3,
    pada = 1,
    optional = true,
    kramaValue = 310070,
    role = SutraRole.Apavada,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    blocks = setOf("3.1.68", "3.1.69", "3.1.77"),
), DerivationSutra {
    override val appliesByDefault = false

    private val named = setOf("01.0958", "01.0959", "01.0985", "04.0102", "01.0545", "04.0104", "04.0011", "06.0102", "01.1033")

    private fun root(context: DerivationState): DerivationTerm? {
        if (context.hasSanadyantaDhatu() || context.hasArdhadhatukaTing() || context.isBhavaKarman()) return null
        if (context.terms.last().sourceTingAffix == null) return null
        if (context.allEffectiveTerms.any { it.upadesha in setOf("श्यन्", "शप्", "श") }) return null
        return context.terms.firstOrNull { it.kind == TermKind.DHATU && it.sourceDhatuId in named }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val (id, vikarana) = if (requireNotNull(root(context)).gana == DhatuGana.DIVADI) "shap" to "शप्" else "shyan" to "श्यन्"
        return DerivationChange(context.insertBeforeTingOrLingAugment(DerivationTerm(id, vikarana, TermKind.PRATYAYA, upadesha = vikarana, createdBySutra = sutra,
            itProcessingPhase = ItProcessingPhase.RAW_UPADESHA)), "3.1.70 gives $vikarana as the other option.")
    }

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "3.1.70 declined: the root keeps its own vikaraṇa.", applied = false))
}
