package dev.panini.ashtadhyayi.adhyaya1.pada3

import dev.panini.analysis.PadaRuleContext
import dev.panini.core.PadaType
import dev.panini.derivation.DerivationalEnvironment.VIPRALAPA

/** 1.3.50 विभाषा विप्रलापे: विप्रवदन्ते मौहूर्ताः, विप्रवदन्ति मौहूर्ताः. */
object VibhashaVipralapeSutra : PadaSutra("1.3.50", "विभाषा विप्रलापे",
    "विरुद्ध कथन वाले सहोच्चारण में वद् से विकल्प से आत्मनेपद होता है।", setOf(PadaType.PARASMAIPADA, PadaType.ATMANEPADA), optional = true) {
    override fun matches(context: PadaRuleContext): Boolean = context.let { c -> c.isRoot("01.1164") && c.says(VIPRALAPA) }
}
