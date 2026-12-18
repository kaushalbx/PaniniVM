package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaMorphologicalFeature
import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType
import dev.panini.sutra.UniversalSamasaTransformation

/** 6.3.127: चितेः कपि. */
object CitehKapiSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.127",
    text = "चितेः कपि",
    hindiExplanation = "कप् परे चिति का अन्त्य स्वर दीर्घ होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630127,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 40,
), SamasaSutra, UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) =
        compoundContext(context) &&
        context.purvaPada.upadesha == "चिति" &&
        SamasaMorphologicalFeature.KAP_DERIVED in context.uttaraPada.morphologicalFeatures
    override fun apply(context: SamasaRuleContext) = changedFirst(context, "चिती", "6.3.127")
}
