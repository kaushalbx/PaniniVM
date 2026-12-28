package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/**
 * 6.3.131 मन्त्रे सोमाश्वेन्द्रियविश्वदेव्यस्य मतौ: in a mantra these four end long before मतुप्: सोमावती, अश्वावती, इन्द्रियावती, विश्वदेव्यावती.
 */
object MantreSomashvendriyaSutra : AngaDirghaSutra("6.3.131", "मन्त्रे सोमाश्वेन्द्रियविश्वदेव्यस्य मतौ",
    "मन्त्र में मतुप् परे सोम, अश्व, इन्द्रिय और विश्वदेव्य का अन्तिम स्वर दीर्घ होता है।", 630131, setOf("मतुँप्"), setOf(DerivationalEnvironment.MANTRA)) {
    private val stems = setOf("सोम", "अश्व", "इन्द्रिय", "विश्वदेव्य")

    override fun fits(state: DerivationState, stem: DerivationTerm) = stem.surface in stems
}
