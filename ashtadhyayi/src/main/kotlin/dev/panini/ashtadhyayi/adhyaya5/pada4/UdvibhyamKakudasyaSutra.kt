package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.core.SamasaType
import dev.panini.sutra.SamasaSutra
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 5.4.148 उद्विभ्यां काकुदस्य: the final of काकुद is elided after उद् or वि. उत्काकुत्, विकाकुत्. */
object UdvibhyamKakudasyaSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.148",
    text = "उद्विभ्यां काकुदस्य",
    hindiExplanation = "उद् और वि के बाद काकुद के अन्त्य का लोप होता है।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540148,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.BAHUVRIHI,
    samasaPriority = 50,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext) =
        context.padas.size >= 2 &&
        context.purvaPada.upadesha in setOf("उत्", "वि") &&
        context.uttaraPada.upadesha == "काकुद"

    override fun apply(context: SamasaRuleContext) = formedWithFinalMember(context, context.uttaraPada.varnas.dropLast(1))
}
