package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.46 एहिमन्ये प्रहासे लृट्: एहि मन्य ओदनं भो॒क्ष्यसे॑. It also keeps 8.1.51 from एहि मन्यसे said in earnest (Kāśikā). */
object EhimanyePrahaseSutra : VakyaSvaraSutra("8.1.46", "एहिमन्ये प्रहासे लृट्",
    "एहि मन्ये से युक्त लृडन्त प्रहास में अनुदात्त नहीं होता।", VakyaKarya.RAKSHA) {
    override fun applies(it: VakyaAsk): Boolean = it.falls && it.word.lakara == Lakara.LRT && it.says(VakyaSense.PRAHASA) && it.ehimanye
}
