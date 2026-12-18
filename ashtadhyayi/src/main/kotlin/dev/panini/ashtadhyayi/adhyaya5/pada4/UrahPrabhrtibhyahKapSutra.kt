package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.core.SamasaType
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.toDevanagari
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

import dev.panini.sutra.SamasaSutra

/**
 * 5.4.151: उरःप्रभृतिभ्यः कप्.
 */
object UrahPrabhrtibhyahKapSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.151",
    text = "उरःप्रभृतिभ्यः कप्",
    hindiExplanation = "उरस् आदि शब्द उत्तरपद हों, तो बहुव्रीहि से कप् समासान्त होता है, जैसे व्यूढोरस्कः।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540151,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.BAHUVRIHI,
), SamasaSutra {
    private val urahPrabhrti = setOf("उरस्", "सर्पिस्", "पुमान्", "अनडुह्", "उरस्क")
    private val uras = listOf(Svara.U, Vyanjana.RA, Svara.A, Vyanjana.SA)

    override fun matches(context: SamasaRuleContext): Boolean {
        if (context.padas.size < 2) return false
        val uttara = context.uttaraPada.upadesha
        return context.samasaType == SamasaType.BAHUVRIHI && (uttara in urahPrabhrti || context.uttaraPada.varnas.takeLast(uras.size) == uras)
    }

    override fun apply(context: SamasaRuleContext): SamasaRuleResult {
        val suffix = listOf(Vyanjana.KA, Svara.A)
        val compoundStem = (context.padas.flatMap { it.varnas } + suffix).toDevanagari()

        return SamasaRuleResult.Formed(
            compoundStem = compoundStem,
            explanation = "5.4.151: Added samāsānta kap-pratyaya after uraḥprabhṛti stem ($compoundStem).",
            samasantaSuffix = suffix.toDevanagari(),
            samasantaAffix = dev.panini.core.SamasantaAffix.KAP,
        )
    }
}
