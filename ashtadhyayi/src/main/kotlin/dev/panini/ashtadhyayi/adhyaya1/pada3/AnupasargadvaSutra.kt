package dev.panini.ashtadhyayi.adhyaya1.pada3

import dev.panini.analysis.PadaRuleContext
import dev.panini.core.PadaType

/** 1.3.43 अनुपसर्गाद्वा: क्रमते, क्रामति. */
object AnupasargadvaSutra : PadaSutra("1.3.43", "अनुपसर्गाद्वा",
    "उपसर्गरहित क्रम् से विकल्प से आत्मनेपद होता है।", setOf(PadaType.PARASMAIPADA, PadaType.ATMANEPADA), optional = true) {
    override fun matches(context: PadaRuleContext): Boolean = context.let { c -> c.isRoot("01.0545") && c.upasargas.isEmpty() && !VrttisargatayaneshuKramahSutra.matches(c) }
}
