package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType
import dev.panini.sutra.UniversalSamasaTransformation

/** 6.3.62: एक तद्धिते च (compound portion). */
object EkaTaddhiteCaSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.62",
    text = "एक तद्धिते च",
    hindiExplanation = "एका का समास में ह्रस्व एक होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630062,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 20,
), SamasaSutra, UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) = context.padas.size >= 2 && context.purvaPada.upadesha == "एका"
    override fun apply(context: SamasaRuleContext) =
        SamasaRuleResult.Formed(firstAndRest(context, "एक"), "6.3.62 substitutes short एक for एका.", memberEdits = mapOf(0 to "एक"))
}
