package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.core.SamasaType
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 6.3.77: नगोऽप्राणिष्वन्यतरस्याम्. */
object NagoApranisuAnyatarasyamSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.77",
    text = "नगोऽप्राणिष्वन्यतरस्याम्",
    hindiExplanation = "अप्राणी अर्थ में नग में नञ् का विकल्प से प्रकृतिभाव होता है।",
    type = SutraType.ANYATARASYAM,
    chapter = 6,
    pada = 3,
    optional = true,
    kramaValue = 630077,
    role = SutraRole.Vidhi,
    action = SutraAction.NIYAMA,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.NAN_TATPURUSA,
    samasaPriority = 40,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        atLeastTwo(context) &&
        context.samasaType == SamasaType.NAN_TATPURUSA &&
        context.purvaPada.upadesha in setOf("न", "नञ्") &&
        context.uttaraPada.upadesha == "ग" &&
        SamasaSemanticRelation.NON_ANIMATE_REFERENT in context.semanticRelations
    override fun apply(context: SamasaRuleContext) = substitution(context, "न", "6.3.77")
}
