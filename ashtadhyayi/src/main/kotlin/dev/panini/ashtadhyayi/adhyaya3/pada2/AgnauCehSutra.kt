package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.91 अग्नौ चेः: अग्निचित्. */
object AgnauCehSutra : KrtAffixSutra(
    "3.2.91", "अग्नौ चेः",
    "भूत में अग्नि उपपद रहते चि से क्विप् होता है।",
    senses = setOf(DerivationalMeaning.KARTR_BHUTA),
    affixes = listOf("क्विप्"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.up("अग्नि") && it.root("चि")
}
