package dev.panini.ashtadhyayi.adhyaya1.pada3

import dev.panini.analysis.PadaRuleContext
import dev.panini.core.PadaType

/** 1.3.45 अकर्मकाच्च: सर्पिषो जानीते: he sets about it by means of ghee. */
object AkarmakaccaJnahSutra : PadaSutra("1.3.45", "अकर्मकाच्च",
    "अकर्मक ज्ञा से आत्मनेपद होता है।", setOf(PadaType.ATMANEPADA)) {
    override fun matches(context: PadaRuleContext): Boolean = context.let { c -> c.isRoot("09.0043") && c.upasargas.isEmpty() && c.akarmaka == true }
}
