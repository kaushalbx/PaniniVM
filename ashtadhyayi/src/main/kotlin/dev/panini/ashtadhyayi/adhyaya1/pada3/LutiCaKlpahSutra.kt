package dev.panini.ashtadhyayi.adhyaya1.pada3

import dev.panini.analysis.PadaRuleContext
import dev.panini.core.Lakara
import dev.panini.core.PadaType

/** 1.3.93 लुटि च कॢपः: कल्प्ता, कल्पिता; कल्प्स्यति, चिकॢप्सति. */
object LutiCaKlpahSutra : PadaSutra("1.3.93", "लुटि च कॢपः",
    "कॢप् से लुट् में तथा स्य और सन् परे विकल्प से परस्मैपद होता है।", setOf(PadaType.PARASMAIPADA, PadaType.ATMANEPADA), optional = true) {
    override fun matches(context: PadaRuleContext): Boolean = context.let { c -> c.dhatu.id == "01.0866" && (c.lakara == Lakara.LUT && c.sanadi.isEmpty() || VrdbhyahSyasanohSutra.matches(c)) }
}
