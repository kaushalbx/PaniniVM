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

/**
 * 6.3.56: वा घोषमिश्रशब्देषु.
 *
 * Vārttika: `NishkeCaVartika`.
 */
object VaGhosamisrasabdesuSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.56",
    text = "वा घोषमिश्रशब्देषु",
    hindiExplanation = "घोष, मिश्र और शब्द उत्तरपद होने पर पाद के स्थान पर विकल्प से पद् होता है।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 3,
    optional = true,
    kramaValue = 630056,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 20,
), SamasaSutra, UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) =
        hasFirst(context, "पाद") &&
        context.uttaraPada.upadesha in setOf("घोष", "मिश्र", "शब्द")
    override fun apply(context: SamasaRuleContext) = replaceFirst(context, "पद्", "6.3.56")
}
