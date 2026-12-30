package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 7.1.96 स्त्रियां च: क्रोष्ट्री, क्रोष्ट्रीभ्याम्, क्रोष्ट्रीभिः. */
object StriyamCaKroshtuSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.96", text = "स्त्रियां च",
    hindiExplanation = "स्त्रीलिङ्ग में क्रोष्टु तृजन्त जैसा होता है।",
    type = SutraType.APAVADA, chapter = 7, pada = 1, optional = false, kramaValue = 710096,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, stage = SutraStage.PRATYAYA_SELECTION, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
    blocks = setOf("4.1.44"),
), DerivationSutra {
    private fun site(context: DerivationState) = context.terms.firstOrNull { it.kind == TermKind.PRATIPADIKA && it.upadesha == "क्रोष्टु" && it.varnas.last() == Svara.U }
        // Before the feminine affix is chosen: a stem in ऋ then takes ङीप् by 4.1.5.
        ?.takeIf { context.effectiveContext.rupa.linga == Linga.STRI && context.terms.none { it.kind == TermKind.PRATYAYA } }

    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && site(context) != null

    override fun apply(context: DerivationState) = DerivationChange(context.krostuAsTrc(requireNotNull(site(context)), sutra).copy(stage = context.stage), "7.1.96 makes क्रोष्टु like a stem in तृच् in the feminine.")
}
