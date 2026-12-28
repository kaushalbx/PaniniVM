package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.72 आमन्त्रितं पूर्वमविद्यमानवत्: देव॑दत्त पच॑सि: the verb has no word before it, and keeps its accent (Kāśikā). */
object AmantritamPurvamSutra : VakyaSvaraSutra("8.1.72", "आमन्त्रितं पूर्वमविद्यमानवत्",
    "पूर्व आमन्त्रित न होने के समान होता है।", VakyaKarya.GANANA) {
    override fun applies(it: VakyaAsk): Boolean = it.judged != null
}
