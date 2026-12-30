package dev.panini.ashtadhyayi.adhyaya1.pada3

import dev.panini.analysis.PadaRuleContext
import dev.panini.core.PadaType
import dev.panini.derivation.DerivationalEnvironment.PRALAMBHANA

/** 1.3.69 गृधिवञ्च्योः प्रलम्भने: माणवकं गर्धयते, माणवकं वञ्चयते. */
object GrdhivancyohPralambhaneSutra : PadaSutra("1.3.69", "गृधिवञ्च्योः प्रलम्भने",
    "ठगने में ण्यन्त गृध् और वञ्च् से आत्मनेपद होता है।", setOf(PadaType.ATMANEPADA)) {
    override fun matches(context: PadaRuleContext): Boolean = context.let { c -> c.causative("04.0161", "01.0216") && c.says(PRALAMBHANA) }
}
