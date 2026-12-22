package dev.panini.ashtadhyayi.adhyaya1.pada4

import dev.panini.ashtadhyayi.adhyaya6.pada4.isDhatuStem
import dev.panini.ashtadhyayi.adhyaya6.pada4.isIyangUvangSthana
import dev.panini.core.ItMarker
import dev.panini.core.Linga
import dev.panini.derivation.*
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.sutra.*

/** 1.4.6 ङिति ह्रस्वश्च, with इयङुवङ्स्थानौ from 1.4.5: a feminine stem in इ or उ, or a stem stated to be a root that takes इयङ् or उवङ्
 * (श्री, भ्रू), is optionally नदी before a ङित् ending: मत्यै, मतये; श्रियै, श्रिये (Kāśikā). The root is stated with the stem, never guessed. */
object NgitiHrasvashCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.4.6", text = "ङिति ह्रस्वश्च",
    hindiExplanation = "ङित् प्रत्यय परे स्त्रीलिङ्ग ह्रस्व इ/उकारान्त को, और इयङ्-उवङ् स्थानी को, विकल्प से नदी संज्ञा होती है: श्रियै, श्रिये।",
    type = SutraType.SAMJNA, chapter = 1, pada = 4, optional = true, kramaValue = 140006,
    role = SutraRole.Samjna, action = SutraAction.SAMJNA, scope = SutraScope.DERIVATION,
    stage = SutraStage.SAMJNA, priority = SutraPriority.APAVADA,
), DerivationSutra {
    private fun target(state: DerivationState): DerivationTerm? = state.terms.zipWithNext().firstOrNull { (stem, suffix) ->
        stem.kind == TermKind.PRATIPADIKA && (stem.varnas.lastOrNull() in setOf(Svara.I, Svara.U) || stem.isIyangUvangSthana()) && // with 1.4.5: श्रियै, श्रिये
            (stem.formedPadaRupa?.linga ?: state.effectiveContext.rupa.linga) == Linga.STRI &&
            state.samjnas.none { it.targetId == stem.id && it.samjna == Samjna.NADI } &&
            suffix.kind == TermKind.PRATYAYA && suffix.itProcessingPhase == ItProcessingPhase.PROCESSED &&
            suffix.hasEffectiveMarker(ItMarker.NGIT)
    }?.first

    override fun matches(context: DerivationState) = target(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val stem = requireNotNull(target(context))
        val samjnas = context.samjnas.filterNot { it.targetId == stem.id && it.samjna == Samjna.GHI }.toSet() +
            SamjnaAssignment(stem.id, Samjna.NADI)
        return DerivationChange(context.copy(samjnas = samjnas),
            "1.4.6 optionally assigns nadī before ṅit; the chosen designation replaces residual Ghi.")
    }
}
