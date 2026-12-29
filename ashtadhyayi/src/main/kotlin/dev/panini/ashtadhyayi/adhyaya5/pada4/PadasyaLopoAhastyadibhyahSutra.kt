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
 * 5.4.138 पादस्य लोपोऽहस्त्यादिभ्यः: the final of पाद is elided after a word of comparison, except हस्तिन् and its
 * group. व्याघ्रपात्.
 */
object PadasyaLopoAhastyadibhyahSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.138",
    text = "पादस्य लोपोऽहस्त्यादिभ्यः",
    hindiExplanation = "हस्तिन् आदि को छोड़कर उपमान के बाद पाद के अन्त्य का लोप होता है।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540138,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.BAHUVRIHI,
    samasaPriority = 20,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        context.uttaraPada.upadesha == "पाद" &&
        context.purvaPada.upadesha != "हस्तिन्" &&
        SamasaSemanticRelation.QUALIFIER_QUALIFIED in context.semanticRelations

    override fun apply(context: SamasaRuleContext) =
        formedWithFinalMember(context, listOf(Vyanjana.PA, Svara.AA, Vyanjana.DA))
}
