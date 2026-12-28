package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.61 अहेति विनियोगे च: त्वमह ग्रामं गच्छ॑, त्वमहारण्यं ग॒च्छ॒ (Kāśikā). */
object AhetiViniyogeCaSutra : VakyaSvaraSutra("8.1.61", "अहेति विनियोगे च",
    "अह के योग में विनियोग और आचारभेद में पहला तिङन्त अनुदात्त नहीं होता।", VakyaKarya.RAKSHA) {
    override fun applies(it: VakyaAsk): Boolean = it.falls && it.firstVerb && (it.says(VakyaSense.KSHIYA) || it.says(VakyaSense.VINIYOGA)) && it.said("अह")
}
