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

/** 5.4.134 जायाया निङ्: the final of जाया is replaced by निङ्. युवजानिः. */
object JayayaNinSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.134",
    text = "जायाया निङ्",
    hindiExplanation = "जाया-अन्त बहुव्रीहि को निङ् आदेश होता है।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540134,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.BAHUVRIHI,
    samasaPriority = 10,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) = context.padas.size >= 2 && context.uttaraPada.upadesha == "जाया"

    override fun apply(context: SamasaRuleContext) =
        formedWithFinalMember(context, context.uttaraPada.varnas.dropLast(2) + listOf(Vyanjana.NA, Svara.I))
}
