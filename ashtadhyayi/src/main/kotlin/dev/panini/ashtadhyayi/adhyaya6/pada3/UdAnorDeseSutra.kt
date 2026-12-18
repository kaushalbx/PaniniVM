package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType
import dev.panini.sutra.UniversalSamasaTransformation

/** 6.3.98: ऊदनोर्देशे. */
object UdAnorDeseSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.98",
    text = "ऊदनोर्देशे",
    hindiExplanation = "देशार्थ में अनु के बाद अप् को ऊ आदेश होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630098,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 50,
), SamasaSutra, UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) =
        atLeastTwo(context) &&
        context.purvaPada.upadesha == "अनु" &&
        context.uttaraPada.upadesha == "अप्" &&
        SamasaSemanticRelation.LOCALITY in context.semanticRelations
    override fun apply(context: SamasaRuleContext) =
        SamasaRuleResult.Formed("अनू", "6.3.98 substitutes ऊ for अप् after अनु.", memberEdits = mapOf(1 to "ऊ"))
}
