package dev.panini.ashtadhyayi.adhyaya1.pada3

import dev.panini.analysis.PadaRuleContext
import dev.panini.core.Lakara

/** 1.3.62 पूर्ववत्सनः: आसिसिषते, निविविक्षते; शिशत्सति and मुमूर्षति, since only before शित् had they the ātmanepada. */
object PurvavatsanahSutra : PadaSutra("1.3.62", "पूर्ववत्सनः",
    "सन्नन्त से वैसा ही पद होता है जैसा सन् से पहले धातु का था।", emptySet(), action = dev.panini.sutra.SutraAction.ATIDESHA) {
    override fun matches(context: PadaRuleContext): Boolean = context.sanadi.lastOrNull() == "सन्"

    /** The root is asked as it stands before an affix with no इत् श्, for nothing of that kind follows it now. */
    override fun apply(context: PadaRuleContext) =
        PadaNiyama.decide(context.copy(sanadi = context.sanadi.dropLast(1), lakara = Lakara.LRT, ashis = false)).let { dev.panini.analysis.PadaRuleResult(it.padas) }
}
