package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.3.153 कामप्रवेदनेऽकच्चिति: कामो मे भुञ्जीत भवान्; but कच्चिज्जीवति मे माता. */
object KamapravedaneKaccitiSutra : LakaraSutra(
    "3.3.153", "कामप्रवेदनेऽकच्चिति",
    "इच्छा प्रकट करने में, कच्चित् न हो तो, लिङ् होता है।",
    setOf(Lakara.LING),
) {
    override fun applies(ask: LakaraAsk) = ask.means(LakaraArtha.KAMA_PRAVEDANA) && !ask.beside("कच्चित्")
}
