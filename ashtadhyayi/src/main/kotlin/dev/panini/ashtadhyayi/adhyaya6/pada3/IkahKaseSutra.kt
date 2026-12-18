package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.shiksha.Samjna
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType
import dev.panini.sutra.UniversalSamasaTransformation

/** 6.3.123: इकः काशे. */
object IkahKaseSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.123",
    text = "इकः काशे",
    hindiExplanation = "काश उत्तरपद से पहले इकन्त उपसर्ग का दीर्घ होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630123,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 30,
), SamasaSutra, UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) =
        compoundContext(context) &&
        context.uttaraPada.upadesha == "काश" &&
        Samjna.UPASARGA in context.purvaPada.samjnas &&
        hasIkFinal(context.purvaPada)
    override fun apply(context: SamasaRuleContext) = changedFirst(context, lengthenFinal(context.purvaPada), "6.3.123")
}
