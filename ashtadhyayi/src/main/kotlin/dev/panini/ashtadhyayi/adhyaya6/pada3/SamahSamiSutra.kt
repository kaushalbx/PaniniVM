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

/** 6.3.93: समः समि. */
object SamahSamiSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.93",
    text = "समः समि",
    hindiExplanation = "अञ्च् से पहले सम् के स्थान पर समि होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630093,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 40,
), SamasaSutra, UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) =
        atLeastTwo(context) &&
        context.purvaPada.upadesha in setOf("सम्", "सम") &&
        context.uttaraPada.upadesha == "अञ्च्"
    override fun apply(context: SamasaRuleContext) = substitution(context, "समि", "6.3.93")
}
