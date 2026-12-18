package dev.panini.ashtadhyayi.adhyaya5.pada4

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

/** 5.4.99 नावो द्विगोः: a dvigu ending in नौ takes टच्. द्विनावम्. */
object NavoDvigohSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.99",
    text = "नावो द्विगोः",
    hindiExplanation = "नौ-अन्त द्विगु से टच् समासान्त होता है।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540099,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.DVIGU,
    samasaPriority = 10,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        context.uttaraPada.upadesha in setOf("नौ", "नाव")

    override fun apply(context: SamasaRuleContext) =
        formedWithFinalMember(context, if (context.uttaraPada.varnas.lastOrNull() == Svara.AU) context.uttaraPada.varnas.dropLast(1) + listOf(Svara.AA, Vyanjana.VA, Svara.A) else context.uttaraPada.varnas)
}
