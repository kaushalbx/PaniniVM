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

/** 5.4.128 द्विदण्ड्यादिभ्यश्च: द्विदण्डि and the rest of its group are given ready-made with इच्. द्विदण्डि. */
object DvidandyadibhyasCaSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.128",
    text = "द्विदण्ड्यादिभ्यश्च",
    hindiExplanation = "द्विदण्डि आदि शब्द इच् समासान्त के साथ निपातित हैं।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540128,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.BAHUVRIHI,
    samasaPriority = 10,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        SamasaSemanticRelation.LEXICAL_GANA_MEMBERSHIP in context.semanticRelations &&
        context.purvaPada.upadesha in setOf("द्वि", "त्रि")

    override fun apply(context: SamasaRuleContext) =
        SamasaRuleResult.Formed(
            (context.padas.dropLast(1).flatMap { it.varnas } + context.uttaraPada.varnas.dropLast(1) + Svara.I).toDevanagari(),
            "$number substitutes इ at the final member boundary.",
            memberEdits = mapOf(context.padas.lastIndex to (context.uttaraPada.varnas.dropLast(1) + Svara.I).toDevanagari()),
        )
}
