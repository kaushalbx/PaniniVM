package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.core.Lakara
import dev.panini.derivation.DerivationChange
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
 * 3.1.38 उषविदजागृभ्योऽन्यतरस्याम्: उष् (दाहे), विद् (ज्ञाने) and जागृ optionally take आम् before लिट्: ओषाञ्चकार, विदाञ्चकार,
 * जागराञ्चकार, beside उवोष, विवेद, जजागार (Kāśikā).
 */
object UshavidajabhyashChaSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.38", text = "उषविदजागृभ्योऽन्यतरस्याम्",
    hindiExplanation = "उष्, विद् तथा जागृ धातुओं से लिट् लकार में विकल्प से 'आम्' प्रत्यय होता है।",
    type = SutraType.VIBHASHA, chapter = 3, pada = 1, optional = true, kramaValue = 310038,
    role = SutraRole.Apavada, action = SutraAction.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION,
), DerivationSutra {
    override val appliesByDefault = false

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "3.1.38 declined: no आम्.", applied = false))

    override fun matches(context: DerivationState): Boolean =
        sutra !in context.appliedSutras && context.effectiveContext.rupa.lakara == Lakara.LIT &&
        context.effectiveContext.requestedSanadi.isEmpty() && context.allEffectiveTerms.none { it.id == "abhyasa" } &&
        context.terms.any { it.sourceDhatuId in setOf("01.0792", "02.0059", "02.0067") } &&
        context.allEffectiveTerms.none { it.upadesha == "आम्" } && context.terms.last().kind == TermKind.PRATYAYA

    override fun apply(context: DerivationState): DerivationChange {
        val am = DerivationTerm("am", "आम्", TermKind.PRATYAYA, upadesha = "आम्")
        return DerivationChange(
            state = context.insertBeforeTingOrLingAugment(am),
            explanation = "3.1.38 prescribes आम् for उष्, विद् or जागृ in लिट्.",
        )
    }
}
