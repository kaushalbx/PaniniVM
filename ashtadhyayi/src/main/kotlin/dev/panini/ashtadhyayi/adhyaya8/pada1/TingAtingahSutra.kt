package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.28 तिङ्ङतिङः: a finite verb after a word that is not one: देवदत्तः प॒च॒ति॒, but भवति पच॑ति (Kāśikā). */
object TingAtingahSutra : VakyaSvaraSutra("8.1.28", "तिङ्ङतिङः",
    "अतिङन्त पद से परे तिङन्त पद सर्वथा अनुदात्त होता है।", VakyaKarya.NIGHATA) {
    override fun applies(it: VakyaAsk): Boolean = it.falls
}
