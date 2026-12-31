package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.core.Linga
import dev.panini.core.SamasaType
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 6.3.34: स्त्रियाः पुंवद्भाषितपुंस्कादनूङ् समानाधिकरणे स्त्रियामपूरणीप्रियादिषु. */
object StriyahPumvadBhasitapumskatSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.34",
    text = "स्त्रियाः पुंवद्भाषितपुंस्कादनूङ् समानाधिकरणे स्त्रियामपूरणीप्रियादिषु",
    hindiExplanation = "समानाधिकरण स्त्री उत्तरपद में भाषितपुंस्क स्त्री पूर्वपद का पुंवद्भाव होता है, निर्दिष्ट अपवादों को छोड़कर।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630034,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.KARMADHARAYA,
    samasaPriority = 20,
), SamasaSutra, dev.panini.sutra.UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) =
        (context.samasaType == SamasaType.KARMADHARAYA && context.outputLinga == Linga.STRI ||
            // 6.3.36 names मानिन्, which need not be feminine or of the same case: दर्शनीयमानी.
            context.uttaraPada.upadesha == "मानिन्" && context.samasaType in setOf(SamasaType.TATPURUSA, SamasaType.UPAPADA_TATPURUSA) ||
            // उन्मत्तगङ्गम् (2.1.21), whose members are of the same case too.
            context.samasaType == SamasaType.AVYAYIBHAVA && context.purvaPada.linga == Linga.STRI && context.uttaraPada.linga == Linga.STRI ||
            context.samasaType == SamasaType.BAHUVRIHI && context.uttaraPada.linga == Linga.STRI) &&
        pumvadEligible(context)
    override fun apply(context: SamasaRuleContext) = masculineStem(context, "6.3.34")
}
