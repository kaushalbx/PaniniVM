package dev.panini.ashtadhyayi.adhyaya1.pada3

import dev.panini.analysis.PadaRuleContext
import dev.panini.core.Lakara
import dev.panini.core.PadaType

/** 1.3.91 द्युद्भ्यो लुङि: व्यद्युतत्, व्यद्योतिष्ट. */
object DyudbhyoLuniSutra : PadaSutra("1.3.91", "द्युद्भ्यो लुङि",
    "द्युतादि से लुङ् में विकल्प से परस्मैपद होता है।", setOf(PadaType.PARASMAIPADA, PadaType.ATMANEPADA), optional = true) {
    /** द्युत दीप्तौ to कृपू सामर्थ्ये. */
    private val dyutadi = (842..866).map { "01.0$it" }.toSet()

    override fun matches(context: PadaRuleContext): Boolean = context.let { c -> c.dhatu.id in dyutadi && c.sanadi.isEmpty() && c.lakara == Lakara.LUNG }
}
