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

/** 6.3.72: रात्रेः कृति विभाषा. */
object RatrehKrtiVibhasaSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.72",
    text = "रात्रेः कृति विभाषा",
    hindiExplanation = "कृत्-व्युत्पन्न उत्तरपद से पहले रात्रि को विकल्प से मुम् आगम होता है।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 3,
    optional = true,
    kramaValue = 630072,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 30,
), SamasaSutra, UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        context.purvaPada.upadesha == "रात्रि" &&
        SamasaMorphologicalFeature.KRIT_DERIVED in context.uttaraPada.morphologicalFeatures
    override fun apply(context: SamasaRuleContext) = withMum(context, "6.3.72")
}
