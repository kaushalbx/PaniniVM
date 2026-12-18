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

/** 5.4.122 नित्यमसिच् प्रजामेधयोः: प्रजा and मेधा after नञ्, दुस् or सु always take असिच्. अप्रजाः, सुमेधाः. */
object NityamAsicPrajaMedhayohSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.122",
    text = "नित्यमसिच् प्रजामेधयोः",
    hindiExplanation = "नञ्, दुस्, सु के बाद प्रजा और मेधा से असिच् समासान्त नित्य होता है।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540122,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.BAHUVRIHI,
    samasaPriority = 40,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        context.purvaPada.upadesha in setOf("न", "नञ्", "दुस्", "दुर्", "सु") &&
        context.uttaraPada.upadesha in setOf("प्रजा", "मेधा")

    override fun apply(context: SamasaRuleContext) =
        formedWithFinalMember(context, context.uttaraPada.varnas.dropLast(1) + listOf(Svara.A, Vyanjana.SA))
}
