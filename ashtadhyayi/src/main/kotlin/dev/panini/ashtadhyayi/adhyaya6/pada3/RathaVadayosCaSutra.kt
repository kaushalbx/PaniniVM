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

/** 6.3.102: रथवदयोश्च. */
object RathaVadayosCaSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.102",
    text = "रथवदयोश्च",
    hindiExplanation = "रथ और वद से पहले कु के स्थान पर कद् होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630102,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 40,
), SamasaSutra, UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) =
        atLeastTwo(context) &&
        context.purvaPada.upadesha == "कु" &&
        context.uttaraPada.upadesha in setOf("रथ", "वद")
    override fun apply(context: SamasaRuleContext) = substitution(context, "कद्", "6.3.102")
}
