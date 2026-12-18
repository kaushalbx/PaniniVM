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

/** 6.3.60: मन्थौदनसक्तुबिन्दुवज्रभारहारवीवधगाहेषु च. */
object ManthaudanaSaktuBinduVajraSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.60",
    text = "मन्थौदनसक्तुबिन्दुवज्रभारहारवीवधगाहेषु च",
    hindiExplanation = "पठित उत्तरपदों से पहले उदक के स्थान पर विकल्प से उद् होता है।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 3,
    optional = true,
    kramaValue = 630060,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 20,
), SamasaSutra, UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) =
        hasFirst(context, "उदक") &&
        context.uttaraPada.upadesha in setOf("मन्थ", "ओदन", "सक्तु", "बिन्दु", "वज्र", "भार", "हार", "वीवध", "गाह")
    override fun apply(context: SamasaRuleContext) = replaceFirst(context, "उद्", "6.3.60")
}
