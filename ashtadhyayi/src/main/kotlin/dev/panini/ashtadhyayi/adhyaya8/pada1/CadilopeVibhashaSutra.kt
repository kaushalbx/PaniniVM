package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.63 चादिलोपे विभाषा: व्रीहिभिर्यजे॑त, य॒जे॒त॒, यवैर्य॒जे॒त॒ (Kāśikā). */
object CadilopeVibhashaSutra : VakyaSvaraSutra("8.1.63", "चादिलोपे विभाषा",
    "च आदि का लोप हो तो पहला तिङन्त विकल्प से अनुदात्त नहीं होता।", VakyaKarya.RAKSHA, optional = true) {
    override fun applies(it: VakyaAsk): Boolean = it.falls && it.firstVerb && it.verbs > 1 && it.says(VakyaSense.CADI_LOPA)
}
