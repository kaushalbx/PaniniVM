package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.core.SamasaType
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 5.4.94 अनोऽश्मायस्सरसां जातिसंज्ञयोः: अनस्, अश्मन्, अयस् and सरस् take टच् in the name of a kind or a thing.
 * उपानसम्, कालायसम्.
 */
object AnoAsmayassarasamJatisamjnayohSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.94",
    text = "अनोऽश्मायस्सरसां जातिसंज्ञयोः",
    hindiExplanation = "जाति या संज्ञा में अनस्, अश्मन्, अयस्, सरस् से टच् समासान्त होता है।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540094,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.TATPURUSA,
    samasaPriority = 10,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        context.uttaraPada.upadesha in setOf("अनस्", "अश्मन्", "अयस्", "सरस्") &&
        context.semanticRelations.any { it == SamasaSemanticRelation.SPECIES || it == SamasaSemanticRelation.PROPER_NAME }

    override fun apply(context: SamasaRuleContext) =
        formedWithFinalMember(context, if (context.uttaraPada.varnas.lastOrNull() == Vyanjana.NA) context.uttaraPada.varnas.dropLast(1) else context.uttaraPada.varnas + Svara.A)
}
