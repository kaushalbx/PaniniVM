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

/** 5.4.107 अव्ययीभावे शरत्प्रभृतिभ्यः: शरद् and the rest of its group take टच् in an avyayībhāva. उपशरदम्. */
object AvyayibhaveSaratprabhrtibhyahSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.107",
    text = "अव्ययीभावे शरत्प्रभृतिभ्यः",
    hindiExplanation = "अव्ययीभाव में शरद् आदि से टच् समासान्त होता है।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540107,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.AVYAYIBHAVA,
    samasaPriority = 30,
), SamasaSutra {
    private val words = setOf("शरद्", "शरत्", "विपाश्", "अनस्", "मनस्", "उपानह्", "दिव्",
        "हिमवत्", "अनडुह्", "दिश्", "दृश्", "चतुर्", "यद्", "तद्", "पथिन्", "जरा")

    override fun matches(context: SamasaRuleContext) = context.padas.size >= 2 &&
        (context.uttaraPada.upadesha in words || (context.uttaraPada.upadesha == "अक्षि" &&
            context.purvaPada.upadesha in setOf("प्रति", "पर", "सम्", "अनु")))

    override fun apply(context: SamasaRuleContext): SamasaRuleResult.Formed = when (context.uttaraPada.upadesha) {
        "पथिन्" -> formedWithFinalMember(context, context.uttaraPada.varnas.dropLast(2) + Svara.A)
        "अक्षि" -> formedWithFinalMember(context, context.uttaraPada.varnas.dropLast(1) + Svara.A)
        "जरा" -> formedWithFinalMember(context, context.uttaraPada.varnas.dropLast(1) + listOf(Svara.A, Vyanjana.SA, Svara.A))
        else -> formedWithSuffix(context, listOf(Svara.A))
    }
}
