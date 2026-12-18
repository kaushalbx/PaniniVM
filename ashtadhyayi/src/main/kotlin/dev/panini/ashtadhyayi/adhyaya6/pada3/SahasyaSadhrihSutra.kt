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

/** 6.3.95: सहस्य सध्रिः. */
object SahasyaSadhrihSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.95",
    text = "सहस्य सध्रिः",
    hindiExplanation = "अञ्च् से पहले सह के स्थान पर सध्रि होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630095,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 60,
), SamasaSutra, UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) =
        atLeastTwo(context) &&
        context.purvaPada.upadesha == "सह" &&
        context.uttaraPada.upadesha == "अञ्च्"
    override fun apply(context: SamasaRuleContext) = substitution(context, "सध्रि", "6.3.95")
}
