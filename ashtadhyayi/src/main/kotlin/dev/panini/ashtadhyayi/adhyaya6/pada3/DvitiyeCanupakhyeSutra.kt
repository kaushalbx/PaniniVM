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

/** 6.3.80: द्वितीये चानुपाख्ये. */
object DvitiyeCanupakhyeSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.80",
    text = "द्वितीये चानुपाख्ये",
    hindiExplanation = "अनुपाख्य द्वितीय वस्तु के सम्बन्ध में सह के स्थान पर स होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630080,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 30,
), SamasaSutra, UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) =
        isSaha(context) &&
        SamasaSemanticRelation.INDIRECT_SECOND in context.semanticRelations
    override fun apply(context: SamasaRuleContext) = saStem(context, "6.3.80")
}
