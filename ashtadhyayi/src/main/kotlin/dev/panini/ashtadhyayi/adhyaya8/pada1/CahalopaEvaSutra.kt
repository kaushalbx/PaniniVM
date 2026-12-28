package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.62 चाहलोप एवेत्यवधारणम्: देवदत्त एव ग्रामं गच्छ॑तु, स देवदत्त एवारण्यं ग॒च्छ॒तु॒ (Kāśikā). */
object CahalopaEvaSutra : VakyaSvaraSutra("8.1.62", "चाहलोप एवेत्यवधारणम्",
    "च या अह का लोप हो और अवधारण में एव हो तो पहला तिङन्त अनुदात्त नहीं होता।", VakyaKarya.RAKSHA) {
    override fun applies(it: VakyaAsk): Boolean = it.falls && it.firstVerb && it.verbs > 1 && it.says(VakyaSense.CADI_LOPA) && it.says(VakyaSense.AVADHARANA) && it.said("एव")
}
