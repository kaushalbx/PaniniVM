package dev.panini.ashtadhyayi.adhyaya1.pada3

import dev.panini.analysis.PadaRuleContext
import dev.panini.core.PadaType

/** 1.3.60 शदेः शितः: शीयते; शत्स्यति. The sūtra restricts, so elsewhere it is parasmaipada. */
object ShadehShitahSutra : PadaSutra("1.3.60", "शदेः शितः",
    "शित् के विषय में शद् से आत्मनेपद होता है।", setOf(PadaType.ATMANEPADA, PadaType.PARASMAIPADA)) {
    override fun matches(context: PadaRuleContext): Boolean = context.let { c -> c.dhatu.id in setOf("01.0991", "06.0164") && c.sanadi.isEmpty() }

    override fun apply(context: PadaRuleContext) = dev.panini.analysis.PadaRuleResult(setOf(
        if (context.beforeShit) PadaType.ATMANEPADA else PadaType.PARASMAIPADA))
}
