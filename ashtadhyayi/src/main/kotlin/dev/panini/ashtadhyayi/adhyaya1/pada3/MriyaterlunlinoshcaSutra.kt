package dev.panini.ashtadhyayi.adhyaya1.pada3

import dev.panini.analysis.PadaRuleContext
import dev.panini.core.Lakara
import dev.panini.core.PadaType

/** 1.3.61 म्रियतेर्लुङ्लिङोश्च: म्रियते, अमृत, मृषीष्ट; मरिष्यति, ममार. */
object MriyaterlunlinoshcaSutra : PadaSutra("1.3.61", "म्रियतेर्लुङ्लिङोश्च",
    "मृ से केवल लुङ्, लिङ् और शित् के विषय में आत्मनेपद होता है।", setOf(PadaType.ATMANEPADA, PadaType.PARASMAIPADA)) {
    override fun matches(context: PadaRuleContext): Boolean = context.let { c -> c.dhatu.id == "06.0139" && c.sanadi.isEmpty() }

    override fun apply(context: PadaRuleContext) = dev.panini.analysis.PadaRuleResult(setOf(
        if (context.beforeShit || context.lakara == Lakara.LUNG || context.lakara == Lakara.LING) PadaType.ATMANEPADA else PadaType.PARASMAIPADA))
}
