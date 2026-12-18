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

/** 6.3.104: का पथ्यक्षयोः. */
object KaPathyAksayohSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.104",
    text = "का पथ्यक्षयोः",
    hindiExplanation = "पथिन् और अक्ष से पहले कु के स्थान पर का होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630104,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 50,
), SamasaSutra, UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) =
        atLeastTwo(context) &&
        context.purvaPada.upadesha == "कु" &&
        context.uttaraPada.upadesha in setOf("पथिन्", "अक्ष")
    override fun apply(context: SamasaRuleContext) = substitution(context, "का", "6.3.104")
}
