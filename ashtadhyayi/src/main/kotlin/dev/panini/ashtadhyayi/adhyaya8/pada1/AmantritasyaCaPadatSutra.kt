package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.19 आमन्त्रितस्य च: a vocative after another word of the sentence: पचसि दे॒व॒द॒त्त॒ (Kāśikā). */
object AmantritasyaCaPadatSutra : VakyaSvaraSutra("8.1.19", "आमन्त्रितस्य च",
    "पद से परे सम्बोधन सर्वथा अनुदात्त होता है।", VakyaKarya.NIGHATA) {
    override fun applies(it: VakyaAsk): Boolean = it.word.kind == VakyaWordKind.AMANTRITA && it.afterPada
}
