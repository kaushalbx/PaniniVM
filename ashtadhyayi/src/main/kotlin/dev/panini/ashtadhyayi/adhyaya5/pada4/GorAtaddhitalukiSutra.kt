package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.analysis.SamasaMorphologicalFeature
import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.core.SamasaType
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 5.4.92 गोरतद्धितलुकि: a tatpuruṣa ending in गो takes टच्, unless a taddhita has been elided. परमगवः. */
object GorAtaddhitalukiSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.92",
    text = "गोरतद्धितलुकि",
    hindiExplanation = "तद्धित-लुक् न होने पर गो-अन्त तत्पुरुष से टच् समासान्त होता है।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540092,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.TATPURUSA,
    samasaPriority = 10,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        context.uttaraPada.upadesha == "गो" &&
        SamasaMorphologicalFeature.TADDHITA_LUK !in context.uttaraPada.morphologicalFeatures

    override fun apply(context: SamasaRuleContext) =
        formedWithFinalMember(context, context.uttaraPada.varnas.dropLast(1) + listOf(Svara.A, Vyanjana.VA, Svara.A))
}
