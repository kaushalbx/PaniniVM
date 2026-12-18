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

/** 6.3.105: ईषदर्थे. */
object IsadArtheSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.105",
    text = "ईषदर्थे",
    hindiExplanation = "ईषदर्थ में कु के स्थान पर का होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630105,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 50,
), SamasaSutra, UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) =
        atLeastTwo(context) &&
        context.purvaPada.upadesha == "कु" &&
        SamasaSemanticRelation.SLIGHT_DEGREE in context.semanticRelations
    override fun apply(context: SamasaRuleContext) = substitution(context, "का", "6.3.105")
}
