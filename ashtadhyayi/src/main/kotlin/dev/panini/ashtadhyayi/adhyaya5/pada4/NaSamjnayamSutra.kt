package dev.panini.ashtadhyayi.adhyaya5.pada4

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

/** 5.4.155 न संज्ञायाम्: कप् is denied in a name. */
object NaSamjnayamSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.155",
    text = "न संज्ञायाम्",
    hindiExplanation = "संज्ञा में कप् का निषेध होता है।",
    type = SutraType.NISHEDHA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540155,
    role = SutraRole.Niyama,
    action = SutraAction.NISHEDHA,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.BAHUVRIHI,
    samasaPriority = 80,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        context.samasaType == SamasaType.BAHUVRIHI &&
        SamasaSemanticRelation.PROPER_NAME in context.semanticRelations

    override fun apply(context: SamasaRuleContext) = SamasaRuleResult.NotApplicable
}
