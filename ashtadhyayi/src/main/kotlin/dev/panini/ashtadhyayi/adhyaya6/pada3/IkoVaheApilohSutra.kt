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

/** 6.3.121: इको वहेऽपीलोः. */
object IkoVaheApilohSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.121",
    text = "इकः वहे अपीलोः",
    hindiExplanation = "पीलु को छोड़कर वह उत्तरपद से पहले इक् का दीर्घ होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630121,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 30,
), SamasaSutra, UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) =
        compoundContext(context) &&
        context.uttaraPada.upadesha == "वह" &&
        context.purvaPada.upadesha != "पीलु" &&
        hasIkFinal(context.purvaPada)
    override fun apply(context: SamasaRuleContext) = changedFirst(context, lengthenFinal(context.purvaPada), "6.3.121")
}
