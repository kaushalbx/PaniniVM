package dev.panini.ashtadhyayi.adhyaya8.pada1

import dev.panini.core.*
import dev.panini.derivation.*

/** 8.1.27 तिङो गोत्रादीनि कुत्सनाभीक्ष्ण्ययोः: पचति गो॒त्र॒म्. नाम is so by option (पचति ना॒म॒, पचति नाम॑) (Kāśikā). */
object TinoGotradiniSutra : VakyaSvaraSutra("8.1.27", "तिङो गोत्रादीनि कुत्सनाभीक्ष्ण्ययोः",
    "तिङन्त से परे गोत्रादि कुत्सन और आभीक्ष्ण्य में अनुदात्त होते हैं।", VakyaKarya.NIGHATA) {
    override fun applies(it: VakyaAsk): Boolean = it.gotradi(it.word) && it.before.dropLastWhile { w -> w.kind == VakyaWordKind.AMREDITA }.lastOrNull()?.kind == VakyaWordKind.TINANTA
    override fun optionalHere(it: VakyaAsk) = it.word.stem == "नाम"
}
