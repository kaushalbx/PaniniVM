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

/**
 * 6.3.57: उदकस्योदः संज्ञायाम्.
 *
 * Vārttika: `UttarapadasyodakasyodahSamjnayamVartika`.
 */
object UdakasyodahSamjnayamSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.57",
    text = "उदकस्योदः संज्ञायाम्",
    hindiExplanation = "संज्ञा में उदक के स्थान पर उद होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630057,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 30,
), SamasaSutra, UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) =
        hasFirst(context, "उदक") &&
        SamasaSemanticRelation.PROPER_NAME in context.semanticRelations
    override fun apply(context: SamasaRuleContext) = replaceFirst(context, "उद", "6.3.57")
}
