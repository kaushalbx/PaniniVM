package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.45 लोपे विभाषा: देवदत्तः पच॑ति, आहोस्वित् पठ॑ति (Kāśikā). */
object LopeVibhashaSutra : VakyaSvaraSutra("8.1.45", "लोपे विभाषा",
    "किम् न कहा गया हो तो विकल्प से।", VakyaKarya.RAKSHA, optional = true) {
    override fun applies(it: VakyaAsk): Boolean = it.falls && it.kriyaPrashna && !it.said("किम्")
}
