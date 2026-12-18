package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.core.SamasaType
import dev.panini.shiksha.Svara
import dev.panini.shiksha.toDevanagari
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 5.4.127 इच् कर्मव्यतिहारे: a bahuvrīhi of reciprocal action takes इच्. केशाकेशि. */
object IcKarmavyatihareSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.127",
    text = "इच् कर्मव्यतिहारे",
    hindiExplanation = "कर्मव्यतिहार (परस्पर क्रिया) में बहुव्रीहि से इच् समासान्त होता है।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540127,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.BAHUVRIHI,
    samasaPriority = 10,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        SamasaSemanticRelation.RECIPROCAL_ACTION in context.semanticRelations

    override fun apply(context: SamasaRuleContext) =
        SamasaRuleResult.Formed(
            (context.padas.dropLast(1).flatMap { it.varnas } + context.uttaraPada.varnas.dropLast(1) + Svara.I).toDevanagari(),
            "$number substitutes इ at the final member boundary.",
            memberEdits = mapOf(context.padas.lastIndex to (context.uttaraPada.varnas.dropLast(1) + Svara.I).toDevanagari()),
        )
}
