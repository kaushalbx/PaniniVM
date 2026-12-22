package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.adhyaya6.pada4.isDhatuStem
import dev.panini.ashtadhyayi.adhyaya6.pada4.isIyangUvangSthana
import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.derivation.*
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.sutra.*

/** 1.4.5 वाऽऽमि: before the आम् of the genitive plural, a stem stated to be a root that takes इयङ् or उवङ् (श्री, भ्रू), not
 * स्त्री, is optionally नदी: श्रीणाम्, श्रियाम् (Kāśikā). */
object VamiSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.4.5", text = "वाऽऽमि",
    hindiExplanation = "आम् परे इयङ्-उवङ् स्थानी स्त्रीलिङ्ग शब्द को विकल्प से नदी संज्ञा होती है: श्रीणाम्, श्रियाम्।",
    type = SutraType.SAMJNA, chapter = 1, pada = 4, optional = true, kramaValue = 140005,
    role = SutraRole.Samjna, action = SutraAction.SAMJNA, scope = SutraScope.DERIVATION,
    stage = SutraStage.SAMJNA, priority = SutraPriority.APAVADA,
), DerivationSutra {
    private fun target(state: DerivationState): DerivationTerm? = state.terms.zipWithNext().firstOrNull { (stem, suffix) ->
        stem.kind == TermKind.PRATIPADIKA && stem.isIyangUvangSthana() && // श्रीणाम्, श्रियाम्
            (stem.formedPadaRupa?.linga ?: state.effectiveContext.rupa.linga) == Linga.STRI &&
            state.samjnas.none { it.targetId == stem.id && it.samjna == Samjna.NADI } &&
            suffix.kind == TermKind.PRATYAYA && suffix.itProcessingPhase == ItProcessingPhase.PROCESSED &&
            suffix.sourceSupAffix == dev.panini.core.SupAffix.AM_6
    }?.first

    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val stem = requireNotNull(target(context))
        val samjnas = context.samjnas.filterNot { it.targetId == stem.id && it.samjna == Samjna.GHI }.toSet() +
            SamjnaAssignment(stem.id, Samjna.NADI)
        return DerivationChange(context.copy(samjnas = samjnas),
            "1.4.5 optionally assigns nadī before आम्.")
    }
}
