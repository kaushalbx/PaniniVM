package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.analysis.SamasaRuleContext
import dev.panini.analysis.SamasaRuleResult
import dev.panini.core.SamasaType
import dev.panini.shiksha.Samjna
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
 * 5.4.153: नद्यृतश्च.
 */
object NadyrtaschaSutra : Sutra<SamasaRuleContext, SamasaRuleResult>(
    number = "5.4.153",
    text = "नद्यृतश्च",
    hindiExplanation = "नदी-संज्ञक शब्द या ऋकार पर समाप्त होने वाले बहुव्रीहि से कप् समासान्त होता है, जैसे बहुकुमारीकः, बहुकर्तृकः।",
    type = SutraType.NITYA,
    chapter = 5,
    pada = 4,
    optional = false,
    kramaValue = 540153,
    role = SutraRole.Vidhi,
    action = SutraAction.PRATYAYA_SELECTION,
    scope = SutraScope.DERIVATION,
    samasaType = SamasaType.BAHUVRIHI,
), SamasaSutra {
    override fun matches(context: SamasaRuleContext): Boolean {
        if (context.padas.size < 2) return false
        return context.samasaType == SamasaType.BAHUVRIHI &&
            (Samjna.NADI in context.uttaraPada.samjnas || context.uttaraPada.varnas.lastOrNull() == Svara.R ||
                // 1.4.3: a feminine in ई or ऊ is नदी.
                context.uttaraPada.linga == dev.panini.core.Linga.STRI && context.uttaraPada.varnas.lastOrNull() in setOf(Svara.II, Svara.UU))
    }

    override fun apply(context: SamasaRuleContext): SamasaRuleResult {
        val suffix = listOf(Vyanjana.KA, Svara.A)
        val compoundStem = (context.padas.flatMap { it.varnas } + suffix).toDevanagari()

        return SamasaRuleResult.Formed(
            compoundStem = compoundStem,
            explanation = "5.4.153: Added samāsānta kap-pratyaya after Nadī/ṛ-ending stem ($compoundStem).",
            samasantaSuffix = suffix.toDevanagari(),
            samasantaAffix = dev.panini.core.SamasantaAffix.KAP,
        )
    }
}
