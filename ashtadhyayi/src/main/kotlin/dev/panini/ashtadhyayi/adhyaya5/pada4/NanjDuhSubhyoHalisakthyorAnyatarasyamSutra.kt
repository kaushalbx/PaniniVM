package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.core.SamasaType
import dev.panini.shiksha.Svara
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 5.4.121 नञ्दुःसुभ्यो हलिसक्थ्योरन्यतरस्याम्: हलि and सक्थि after नञ्, दुस् or सु optionally take अच्. अहलः /
 * अहलिः.
 */
object NanjDuhSubhyoHalisakthyorAnyatarasyamSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.121",
    text = "नञ्दुःसुभ्यो हलिसक्थ्योरन्यतरस्याम्",
    hindiExplanation = "नञ्, दुस्, सु के बाद हलि और सक्थि से अच् समासान्त विकल्प से होता है।",
    type = SutraType.VIBHASHA,
    chapter = 5,
    pada = 4,
    optional = true,
    kramaValue = 540121,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.BAHUVRIHI,
    samasaPriority = 30,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        context.purvaPada.upadesha in setOf("न", "नञ्", "दुस्", "दुर्", "सु") &&
        context.uttaraPada.upadesha in setOf("हलि", "सक्थि")

    override fun apply(context: SamasaRuleContext) =
        formedWithFinalMember(context, context.uttaraPada.varnas.dropLast(1) + Svara.A)
}
