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

/** 6.3.52: पादस्य पदाज्यातिगोपहतेषु. */
object PadasyaPadajyatigopahatesuSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.52",
    text = "पादस्य पदाज्यातिगोपहतेषु",
    hindiExplanation = "आजि, आति, ग और उपहत उत्तरपद होने पर पाद के स्थान पर पद् होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630052,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 20,
), SamasaSutra, UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) =
        hasFirst(context, "पाद") &&
        context.uttaraPada.upadesha in setOf("आजि", "आति", "ग", "उपहत")
    override fun apply(context: SamasaRuleContext) = replaceFirst(context, "पद्", "6.3.52")
}
