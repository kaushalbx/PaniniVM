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

/** 6.3.129: नरे संज्ञायाम्. */
object NareSamjnayamSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.129",
    text = "नरे संज्ञायाम्",
    hindiExplanation = "संज्ञा में नर से पहले विश्व का विश्वा आदेश होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630129,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 40,
), SamasaSutra, UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) =
        compoundContext(context) &&
        context.purvaPada.upadesha == "विश्व" &&
        context.uttaraPada.upadesha == "नर" &&
        SamasaSemanticRelation.PROPER_NAME in context.semanticRelations
    override fun apply(context: SamasaRuleContext) = changedFirst(context, "विश्वा", "6.3.129")
}
