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

/** 6.3.90: इदंकिमोरीश्की. */
object IdamKimorIskiSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.90",
    text = "इदंकिमोरीश्की",
    hindiExplanation = "दृक्-दृश से पहले इदम् को ई और किम् को की आदेश होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630090,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 50,
), SamasaSutra, UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) =
        atLeastTwo(context) &&
        context.purvaPada.upadesha in setOf("इदम्", "किम्") &&
        context.uttaraPada.upadesha in setOf("दृक्", "दृश")
    override fun apply(context: SamasaRuleContext) =
        substitution(context, if (context.purvaPada.upadesha == "इदम्")"ई" else "की", "6.3.90")
}
