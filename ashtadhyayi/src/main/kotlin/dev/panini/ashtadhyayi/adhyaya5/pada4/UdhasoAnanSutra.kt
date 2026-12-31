package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.core.SamasaType
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 5.4.131 ऊधसोऽनङ्: the final of ऊधस् is replaced by अनङ्. कुण्डोध्नी.
 *
 * Vārttika: `UdhasoNangiStrigrahanamVartika`.
 */
object UdhasoAnanSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.131",
    text = "ऊधसोऽनङ्",
    hindiExplanation = "ऊधस्-अन्त बहुव्रीहि को अनङ् आदेश होता है।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540131,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.BAHUVRIHI,
    samasaPriority = 10,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) = context.padas.size >= 2 && context.uttaraPada.upadesha == "ऊधस्" && dev.panini.ashtadhyayi.vartika.adhyaya5.pada4.UdhasoNangiStrigrahanamVartika.allows(context)

    override fun apply(context: SamasaRuleContext) =
        formedWithFinalMember(context, context.uttaraPada.varnas.dropLast(1) + Vyanjana.NA)
}
