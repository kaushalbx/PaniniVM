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

/** 6.3.108: पथि च च्छन्दसि. */
object PathiCaChandasiSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.108",
    text = "पथि च च्छन्दसि",
    hindiExplanation = "छन्दस् में पथिन् से पहले कु के स्थान पर का होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630108,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 60,
), SamasaSutra, UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) =
        atLeastTwo(context) &&
        context.purvaPada.upadesha == "कु" &&
        context.uttaraPada.upadesha == "पथिन्" &&
        SamasaSemanticRelation.VEDIC_REGISTER in context.semanticRelations
    override fun apply(context: SamasaRuleContext) = substitution(context, "का", "6.3.108")
}
