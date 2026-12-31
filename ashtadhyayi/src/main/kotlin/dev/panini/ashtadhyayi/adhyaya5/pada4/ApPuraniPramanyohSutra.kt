package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.analysis.SamasaMorphologicalFeature
import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.core.SamasaType
import dev.panini.shiksha.Svara
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 5.4.116 अप् पूरणीप्रमाण्योः: a bahuvrīhi ending in a feminine ordinal or in प्रमाणी takes अप्. कल्याणीपञ्चमा
 * रात्रयः.
 *
 * Vārttika: `NeturNakshatreVartika`.
 */
object ApPuraniPramanyohSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.116",
    text = "अप् पूरणीप्रमाण्योः",
    hindiExplanation = "पूरणी-प्रत्ययान्त और प्रमाणी में अन्त होने वाले बहुव्रीहि से अप् समासान्त होता है।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540116,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.BAHUVRIHI,
    samasaPriority = 10,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        (SamasaMorphologicalFeature.ORDINAL in context.uttaraPada.morphologicalFeatures || context.uttaraPada.upadesha == "प्रमाणी")

    override fun apply(context: SamasaRuleContext) = formedWithSuffix(context, listOf(Svara.A))
}
