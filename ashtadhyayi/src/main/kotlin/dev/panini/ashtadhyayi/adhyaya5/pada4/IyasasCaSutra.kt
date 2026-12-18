package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.analysis.SamasaMorphologicalFeature
import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.core.SamasaType
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 5.4.156 ईयसश्च: कप् is denied after a word ending in ईयस्. बहुश्रेयान्. */
object IyasasCaSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.156",
    text = "ईयसश्च",
    hindiExplanation = "ईयस्-अन्त बहुव्रीहि में कप् का निषेध होता है।",
    type = SutraType.NISHEDHA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540156,
    role = SutraRole.Niyama,
    action = SutraAction.NISHEDHA,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.BAHUVRIHI,
    samasaPriority = 80,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        SamasaMorphologicalFeature.IYAS_ENDING in context.uttaraPada.morphologicalFeatures

    override fun apply(context: SamasaRuleContext) = SamasaRuleResult.NotApplicable
}
