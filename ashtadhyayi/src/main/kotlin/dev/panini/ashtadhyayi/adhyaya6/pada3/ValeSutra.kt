package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/**
 * 6.3.118 वले: before वलच् (5.2.112, 5.2.113) the last vowel is long: आसुतीवल, कृषीवल, दन्तावल; not in उत्साहवल, भ्रातृवल, पितृवल. The Kāśikā on 5.2.112 also has पुत्रवल.
 */
object ValeSutra : AngaDirghaSutra("6.3.118", "वले",
    "वलच् प्रत्यय परे पूर्व स्वर दीर्घ होता है: कृषीवल, आसुतीवल।", 630118, setOf("वलच्"), setOf()) {
    private val kept = setOf("उत्साह", "भ्रातृ", "पितृ", "पुत्र")

    override fun fits(state: DerivationState, stem: DerivationTerm) = stem.surface !in kept
}
