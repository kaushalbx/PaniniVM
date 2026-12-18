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

/** 6.3.51: वा शोकष्यञ्रोगेषु (compound-member portion: शोक, रोग). */
object VaSokasyanRogesuSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.51",
    text = "वा शोकष्यञ्रोगेषु",
    hindiExplanation = "शोक और रोग उत्तरपद होने पर हृदय के स्थान पर विकल्प से हृद् होता है।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 3,
    optional = true,
    kramaValue = 630051,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 20,
), SamasaSutra, UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) =
        hasFirst(context, "हृदय") &&
        context.uttaraPada.upadesha in setOf("शोक", "रोग")
    override fun apply(context: SamasaRuleContext) = replaceFirst(context, "हृद्", "6.3.51")
}
