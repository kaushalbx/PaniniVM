package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.core.SamasaType
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

import dev.panini.sutra.SamasaSutra

/** 6.3.6 आत्मनश्च पूरणे: आत्मनापञ्चमः, himself the fifth. */
object AtmanascaPuraneSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.6",
    text = "आत्मनश्च पूरणे",
    hindiExplanation = "पूरण प्रत्ययान्त उत्तरपद परे आत्मन् की तृतीया का अलुक् होता है (आत्मनापञ्चमः)।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630006,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.ALUK_TATPURUSA,
), SamasaSutra, dev.panini.sutra.UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext): Boolean = context.samasaType == SamasaType.TATPURUSA && context.padas.size >= 2 &&
        context.purvaPada.upadesha == "आत्मन्" && context.purvaPadaVibhakti == dev.panini.core.Vibhakti.TRTIYA &&
        dev.panini.analysis.SamasaMorphologicalFeature.ORDINAL in context.uttaraPada.morphologicalFeatures

    override fun apply(context: SamasaRuleContext): SamasaRuleResult = SamasaRuleResult.Formed(
        compoundStem = context.padas.joinToString("") { it.upadesha },
        explanation = "6.3.6 आत्मनश्च पूरणे: आत्मन् keeps its तृतीया before an ordinal.",
        keptCase = dev.panini.core.Vibhakti.TRTIYA,
    )
}
