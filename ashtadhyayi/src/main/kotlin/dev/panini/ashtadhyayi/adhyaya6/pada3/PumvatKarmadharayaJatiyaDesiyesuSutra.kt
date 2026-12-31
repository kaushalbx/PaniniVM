package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaMorphologicalFeature
import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.core.SamasaType
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 6.3.42: पुंवत्कर्मधारयजातीयदेशीयेषु (compound portion): even where 6.3.37–6.3.41 forbid it, as पाचकवृन्दारिका.
 *
 * Vārttika: `KukkutyadinamAndadishuVartika`.
 */
object PumvatKarmadharayaJatiyaDesiyesuSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.42",
    text = "पुंवत्कर्मधारयजातीयदेशीयेषु",
    hindiExplanation = "कर्मधारय में भाषितपुंस्क स्त्री पूर्वपद का पुंवद्भाव होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630042,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.KARMADHARAYA,
    samasaPriority = 10,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        context.samasaType == SamasaType.KARMADHARAYA &&
        context.purvaPada.masculineCounterpart != null &&
        SamasaMorphologicalFeature.FEMININE_UUNG !in context.purvaPada.morphologicalFeatures
    override fun apply(context: SamasaRuleContext) = masculineStem(context, "6.3.42")
}
