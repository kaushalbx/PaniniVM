package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/**
 * 4.2.51 इनित्रकट्यचश्च: खलिनी, गोत्रा, रथकट्या, beside खल्या, गव्या, रथ्या.
 *
 * Vārttika: `KhaladibhyaInirVartika`.
 */
object InitrakatyacashCaSutra : TaddhitaAffixSutra(
    "4.2.51", "इनित्रकट्यचश्च",
    "खल, गो, रथ से क्रम से इनि, त्र, कट्यच् भी होते हैं।",
    setOf(DerivationalMeaning.SAMUHA), listOf("इनि"), vibhasha = true, blocks = setOf("4.2.50"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("खल", "गो", "रथ")
    override fun affixesFor(stem: DerivationTerm, state: DerivationState) = listOf(if (stem.isIn("खल")) "इनि" else if (stem.isIn("गो")) "त्र" else "कट्यच्")
    override val feminine get() = true
}
