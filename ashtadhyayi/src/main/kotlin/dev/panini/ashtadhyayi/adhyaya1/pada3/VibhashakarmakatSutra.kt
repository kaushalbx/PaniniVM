package dev.panini.ashtadhyayi.adhyaya1.pada3

import dev.panini.analysis.PadaRuleContext
import dev.panini.core.PadaType
import dev.panini.core.Upasarga

/** 1.3.85 विभाषाऽकर्मकात्: यावद्भुक्तमुपरमति, यावद्भुक्तमुपरमते. */
object VibhashakarmakatSutra : PadaSutra("1.3.85", "विभाषाऽकर्मकात्",
    "अकर्मक उप-पूर्वक रम् से विकल्प से परस्मैपद होता है।", setOf(PadaType.PARASMAIPADA, PadaType.ATMANEPADA), optional = true) {
    override fun matches(context: PadaRuleContext): Boolean = context.let { c -> c.isRoot("01.0953", "01.0989") && c.upasargas.lastOrNull() == Upasarga.UPA && c.akarmaka == true }
}
