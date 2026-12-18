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

/** 6.3.94: तिरसस्तिर्यलोपे. */
object TirasasTiryAlopeSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.94",
    text = "तिरसस्तिर्यलोपे",
    hindiExplanation = "अलुप्त अकार वाले अञ्च् से पहले तिरस् के स्थान पर तिरि होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630094,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 40,
), SamasaSutra, UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) =
        atLeastTwo(context) &&
        context.purvaPada.upadesha == "तिरस्" &&
        context.uttaraPada.upadesha == "अञ्च्"
    override fun apply(context: SamasaRuleContext) = substitution(context, "तिरि", "6.3.94")
}
