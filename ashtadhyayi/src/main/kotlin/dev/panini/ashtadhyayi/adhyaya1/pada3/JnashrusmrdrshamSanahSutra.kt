package dev.panini.ashtadhyayi.adhyaya1.pada3

import dev.panini.analysis.PadaRuleContext
import dev.panini.core.PadaType

/** 1.3.57 ज्ञाश्रुस्मृदृशां सनः: धर्मं जिज्ञासते, गुरुं शुश्रूषते, नष्टं सुस्मूर्षते, नृपं दिदृक्षते. */
object JnashrusmrdrshamSanahSutra : PadaSutra("1.3.57", "ज्ञाश्रुस्मृदृशां सनः",
    "सन्नन्त ज्ञा, श्रु, स्मृ और दृश् से आत्मनेपद होता है।", setOf(PadaType.ATMANEPADA)) {
    override fun matches(context: PadaRuleContext): Boolean = context.let { c -> c.sanadi == listOf("सन्") && c.dhatu.id in setOf("09.0043", "01.1092", "01.0919", "01.1082", "05.0015", "01.1143") && !NanorjnahSutra.bars(c) && !PratyanbhyamShruvahSutra.bars(c) }
}
