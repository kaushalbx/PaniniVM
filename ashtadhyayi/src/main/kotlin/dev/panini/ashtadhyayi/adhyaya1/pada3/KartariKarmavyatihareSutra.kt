package dev.panini.ashtadhyayi.adhyaya1.pada3

import dev.panini.analysis.PadaRuleContext
import dev.panini.core.PadaType
import dev.panini.derivation.DerivationalEnvironment.KARMA_VYATIHARA

/** 1.3.14 कर्तरि कर्मव्यतिहारे: व्यतिलुनते, व्यतिपुनते: each does the other's work. */
object KartariKarmavyatihareSutra : PadaSutra("1.3.14", "कर्तरि कर्मव्यतिहारे",
    "क्रिया के विनिमय में कर्ता अर्थ में धातु से आत्मनेपद होता है।", setOf(PadaType.ATMANEPADA)) {
    override fun matches(context: PadaRuleContext): Boolean = context.let { c -> c.says(KARMA_VYATIHARA) && !NaGatihimsarthebhyahSutra.bars(c) && !ItaretaranyonyopapadaccaSutra.bars(c) }
}
