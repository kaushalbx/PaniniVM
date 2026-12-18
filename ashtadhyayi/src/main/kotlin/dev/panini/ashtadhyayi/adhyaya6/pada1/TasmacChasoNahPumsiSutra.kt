package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.Linga
import dev.panini.core.SupAffix
import dev.panini.core.Vacana
import dev.panini.core.Vibhakti
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.HasMorphosyntax
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraPriority
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraStage
import dev.panini.sutra.SutraType

object TasmacChasoNahPumsiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.103",
    text = "तस्माच्छसो नः पुंसि",
    hindiExplanation = "पुंसि शस् के सकार के स्थान पर नकार होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610103,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SANDHI,
    priority = SutraPriority.APAVADA,
    blocks = setOf("8.2.66"),
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean =
        context.stage == DerivationStage.PADA_FORMED &&
                HasMorphosyntax(
                    linga = Linga.PUMS,
                    vibhakti = Vibhakti.DVITIYA,
                    vacana = Vacana.BAHUVACANA,
                ).matches(context) &&
                context.droppedTerms.any { suffix ->
                    suffix.sourceSupAffix == SupAffix.SAS && suffix.droppedBySutra == "6.1.102" &&
                        suffix.mergedIntoTermId == context.terms.lastOrNull()?.id
                } && context.terms.lastOrNull()?.varnas?.let { varnas ->
                    varnas.lastOrNull() == Vyanjana.SA &&
                        varnas.getOrNull(varnas.lastIndex - 1) in setOf(Svara.AA, Svara.II, Svara.UU, Svara.RR, Svara.LL)
                } == true

    override fun apply(context: DerivationState): DerivationChange {
        val term = context.terms.last()
        return DerivationChange(
            state = context.replaceTermVarna(term.id, term.varnas.lastIndex, listOf(Vyanjana.NA), sutra)
                .copy(stage = DerivationStage.FINAL),
            explanation = "6.1.103 replaces final स् with न् after the lengthened stem in masculine accusative plural.",
        )
    }
}
