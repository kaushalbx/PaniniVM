package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.analysis.SamasaSemanticRelation
import dev.panini.core.Linga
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
 * 5.4.103 अनसन्तान्नपुंसकाच्छन्दसि: in the Veda a neuter tatpuruṣa ending in अन् or अस् takes टच्, optionally.
 * देवच्छन्दसम्.
 */
object AnasantanNapumsakacChandasiSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.103",
    text = "अनसन्तान्नपुंसकाच्छन्दसि",
    hindiExplanation = "वेद में अन्-अन्त और अस्-अन्त नपुंसक तत्पुरुष से टच् समासान्त होता है।",
    type = SutraType.VIBHASHA,
    chapter = 5,
    pada = 4,
    optional = true,
    kramaValue = 540103,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.TATPURUSA,
    samasaPriority = 10,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) = context.padas.size >= 2 && context.outputLinga == Linga.NAPUMSAKA &&
        SamasaSemanticRelation.VEDIC_REGISTER in context.semanticRelations &&
        context.uttaraPada.varnas.takeLast(2) in setOf(listOf(Svara.A, Vyanjana.NA), listOf(Svara.A, Vyanjana.SA))

    override fun apply(context: SamasaRuleContext) = if (context.uttaraPada.varnas.lastOrNull() == Vyanjana.NA)
        formedWithFinalMember(context, context.uttaraPada.varnas.dropLast(1))
    else formedWithSuffix(context, listOf(Svara.A))
}
