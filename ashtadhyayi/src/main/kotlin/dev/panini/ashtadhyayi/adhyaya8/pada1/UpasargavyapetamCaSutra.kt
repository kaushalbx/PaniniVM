package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.38 उपसर्गव्यपेतं च: यावत् प्रप॒च॒ति॒ शोभनम् (Kāśikā). */
object UpasargavyapetamCaSutra : VakyaSvaraSutra("8.1.38", "उपसर्गव्यपेतं च",
    "पूजा में यावत्-यथा से उपसर्ग मात्र के व्यवधान में भी तिङन्त अनुदात्त होता है।", VakyaKarya.NIGHATA) {
    override fun applies(it: VakyaAsk): Boolean = it.falls && it.says(VakyaSense.PUJA) && it.anantaraButGati("यावत्", "यथा")
}
