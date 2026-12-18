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

/** 6.3.86: चरणे ब्रह्मचारिणि. */
object CaraneBrahmacariniSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.86",
    text = "चरणे ब्रह्मचारिणि",
    hindiExplanation = "समान चरण के ब्रह्मचारी अर्थ में समान के स्थान पर स होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630086,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 30,
), SamasaSutra, UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) =
        atLeastTwo(context) &&
        context.purvaPada.upadesha in setOf("समान", "समान्") &&
        context.uttaraPada.upadesha == "ब्रह्मचारिन्" &&
        SamasaSemanticRelation.COMMON_VEDIC_OBSERVANCE in context.semanticRelations
    override fun apply(context: SamasaRuleContext) = substitution(context, "स", "6.3.86")
}
