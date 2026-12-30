package dev.panini.ashtadhyayi.adhyaya1.pada3

import dev.panini.analysis.PadaRuleContext
import dev.panini.derivation.DerivationalEnvironment.ITARETARA_UPAPADA

/** 1.3.16 इतरेतरान्योन्योपपदाच्च: इतरेतरस्य व्यतिलुनन्ति; and by the vārttika परस्परस्य. */
object ItaretaranyonyopapadaccaSutra : PadaSutra("1.3.16", "इतरेतरान्योन्योपपदाच्च",
    "इतरेतर और अन्योन्य उपपद होने पर कर्मव्यतिहार में आत्मनेपद नहीं होता।", emptySet(), action = dev.panini.sutra.SutraAction.NISHEDHA) {
    /** Whether it holds back the rule before it. */
    fun bars(c: PadaRuleContext): Boolean = c.says(ITARETARA_UPAPADA)

    override fun matches(context: PadaRuleContext): Boolean = false
}
