package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.50 खलगोरथात्: खल्या, गव्या, रथ्या; the word is feminine. */
object KhalagorathatSutra : TaddhitaAffixSutra(
    "4.2.50", "खलगोरथात्",
    "खल, गो और रथ से समूह में य होता है।",
    setOf(DerivationalMeaning.SAMUHA), listOf("य"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("खल", "गो", "रथ")
    override val feminine get() = true
}
