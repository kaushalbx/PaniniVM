package dev.panini.ashtadhyayi.adhyaya1.pada3

import dev.panini.analysis.PadaRuleContext
import dev.panini.core.PadaType

/** 1.3.90 वा क्यषः: लोहितायति, लोहितायते. */
object VaKyashahSutra : PadaSutra("1.3.90", "वा क्यषः",
    "क्यषन्त धातु से विकल्प से परस्मैपद होता है।", setOf(PadaType.PARASMAIPADA, PadaType.ATMANEPADA), optional = true) {
    override fun matches(context: PadaRuleContext): Boolean = context.let { c -> c.sanadi.lastOrNull() == "क्यष्" }
}
