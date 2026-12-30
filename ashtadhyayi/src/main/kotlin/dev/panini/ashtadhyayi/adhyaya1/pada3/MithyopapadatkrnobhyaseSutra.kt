package dev.panini.ashtadhyayi.adhyaya1.pada3

import dev.panini.analysis.PadaRuleContext
import dev.panini.core.PadaType
import dev.panini.derivation.DerivationalEnvironment.MITHYA_ABHYASA

/** 1.3.71 मिथ्योपपदात्कृञोऽभ्यासे: पदं मिथ्या कारयते. */
object MithyopapadatkrnobhyaseSutra : PadaSutra("1.3.71", "मिथ्योपपदात्कृञोऽभ्यासे",
    "मिथ्या उपपद होने पर आवृत्ति में ण्यन्त कृ से आत्मनेपद होता है।", setOf(PadaType.ATMANEPADA)) {
    override fun matches(context: PadaRuleContext): Boolean = context.let { c -> c.causative("08.0010") && c.says(MITHYA_ABHYASA) }
}
