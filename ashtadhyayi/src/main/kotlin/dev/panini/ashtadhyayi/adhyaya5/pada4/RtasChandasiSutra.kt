package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.core.SamasaType
import dev.panini.shiksha.Svara
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 5.4.158 ऋतश्छन्दसि: in the Veda कप् is denied after a word ending in ऋ. हतमाता. */
object RtasChandasiSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.158",
    text = "ऋतश्छन्दसि",
    hindiExplanation = "छन्दस् में ऋकारान्त बहुव्रीहि में कप् का निषेध होता है।",
    type = SutraType.NISHEDHA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540158,
    role = SutraRole.Niyama,
    action = SutraAction.NISHEDHA,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.BAHUVRIHI,
    samasaPriority = 80,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        context.uttaraPada.varnas.lastOrNull() == Svara.R &&
        SamasaSemanticRelation.VEDIC_REGISTER in context.semanticRelations

    override fun apply(context: SamasaRuleContext) = SamasaRuleResult.NotApplicable
}
