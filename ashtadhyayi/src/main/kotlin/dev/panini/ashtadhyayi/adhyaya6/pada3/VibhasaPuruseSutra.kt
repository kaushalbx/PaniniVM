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

/** 6.3.106: विभाषा पुरुषे. */
object VibhasaPuruseSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.106",
    text = "विभाषा पुरुषे",
    hindiExplanation = "पुरुष से पहले कु के स्थान पर विकल्प से का होता है।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 3,
    optional = true,
    kramaValue = 630106,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 50,
), SamasaSutra, UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) =
        atLeastTwo(context) &&
        context.purvaPada.upadesha == "कु" &&
        context.uttaraPada.upadesha == "पुरुष"
    override fun apply(context: SamasaRuleContext) = substitution(context, "का", "6.3.106")
}
