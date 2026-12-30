package dev.panini.ashtadhyayi.adhyaya1.pada3

import dev.panini.analysis.PadaRuleContext
import dev.panini.core.Upasarga

/** 1.3.58 नानोर्ज्ञः: पुत्रमनुजिज्ञासति; धर्मं जिज्ञासते. */
object NanorjnahSutra : PadaSutra("1.3.58", "नानोर्ज्ञः",
    "अनु-पूर्वक सन्नन्त ज्ञा से आत्मनेपद नहीं होता।", emptySet(), action = dev.panini.sutra.SutraAction.NISHEDHA) {
    /** Whether it holds back the rule before it. */
    fun bars(c: PadaRuleContext): Boolean = c.dhatu.id == "09.0043" && c.upasargas.lastOrNull() == Upasarga.ANU

    override fun matches(context: PadaRuleContext): Boolean = false
}
