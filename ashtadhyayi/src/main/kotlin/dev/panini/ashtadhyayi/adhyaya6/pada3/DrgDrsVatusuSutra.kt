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

/** 6.3.89: दृग्दृशवतुषु (compound-member portion). */
object DrgDrsVatusuSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.89",
    text = "दृग्दृशवतुषु",
    hindiExplanation = "दृक् और दृश उत्तरपदों से पहले समान के स्थान पर स होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630089,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 40,
), SamasaSutra, UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) =
        atLeastTwo(context) &&
        context.purvaPada.upadesha in setOf("समान", "समान्") &&
        context.uttaraPada.upadesha in setOf("दृक्", "दृश")
    override fun apply(context: SamasaRuleContext) = substitution(context, "स", "6.3.89")
}
