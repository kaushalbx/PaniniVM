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

/** 6.3.79: ग्रन्थान्ताधिके च. */
object GranthantadhikeCaSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "6.3.79",
    text = "ग्रन्थान्ताधिके च",
    hindiExplanation = "ग्रन्थ के अन्त तक अथवा अधिक अर्थ में सह के स्थान पर स होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630079,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
    samasaPriority = 30,
), SamasaSutra, UniversalSamasaTransformation {
    override fun matches(context: SamasaRuleContext) =
        isSaha(context) &&
        context.semanticRelations.any { it == SamasaSemanticRelation.TEXT_COMPLETION || it == SamasaSemanticRelation.EXCESS }
    override fun apply(context: SamasaRuleContext) = saStem(context, "6.3.79")
}
