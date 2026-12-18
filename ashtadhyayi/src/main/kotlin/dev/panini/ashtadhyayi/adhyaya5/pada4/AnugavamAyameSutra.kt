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

/** 5.4.83 अनुगवमायामे: अनुगव is given ready-made with अच् in the sense of length. अनुगवम्. */
object AnugavamAyameSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.83",
    text = "अनुगवमायामे",
    hindiExplanation = "आयाम (लम्बाई) अर्थ में अनुगव शब्द अच् समासान्त के साथ निपातित है।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540083,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.TATPURUSA,
    samasaPriority = 10,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        context.purvaPada.upadesha == "अनु" &&
        context.uttaraPada.upadesha == "गो" &&
        SamasaSemanticRelation.MEASURE_DIMENSION in context.semanticRelations

    override fun apply(context: SamasaRuleContext) =
        formedWithFinalMember(context, context.uttaraPada.varnas.dropLast(1) + listOf(Svara.A, Vyanjana.VA, Svara.A))
}
