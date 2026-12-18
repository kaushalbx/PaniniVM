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

/** 6.3.125: अष्टनः संज्ञायाम्. */
object AstanaSamjnayamSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.125",
    text = "अष्टनः संज्ञायाम्",
    hindiExplanation = "संज्ञा में अष्टन् का अष्टा आदेश होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630125,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 40,
), SamasaSutra, UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) =
        compoundContext(context) &&
        context.purvaPada.upadesha == "अष्टन्" &&
        SamasaSemanticRelation.PROPER_NAME in context.semanticRelations
    override fun apply(context: SamasaRuleContext) = changedFirst(context, "अष्टा", "6.3.125")
}
