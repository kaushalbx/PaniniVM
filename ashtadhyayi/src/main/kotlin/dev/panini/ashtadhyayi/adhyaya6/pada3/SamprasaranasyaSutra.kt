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

/** 6.3.139: संप्रसारणस्य. */
object SamprasaranasyaSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.139",
    text = "सम्प्रसारणस्य",
    hindiExplanation = "समासपूर्वपद में सम्प्रसारण स्वर दीर्घ होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630139,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 20,
), SamasaSutra, UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) =
        compoundContext(context) &&
        hasVowelFinal(context.purvaPada) &&
        SamasaMorphologicalFeature.SAMPRASARANA_FINAL in context.purvaPada.morphologicalFeatures
    override fun apply(context: SamasaRuleContext) = changedFirst(context, lengthenFinal(context.purvaPada), "6.3.139")
}
