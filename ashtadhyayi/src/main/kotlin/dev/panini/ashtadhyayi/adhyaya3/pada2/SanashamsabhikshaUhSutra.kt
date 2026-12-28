package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.2.168 सनाशंसभिक्ष उः: चिकीर्षु, आशंसु, भिक्षु. */
object SanashamsabhikshaUhSutra : KrtAffixSutra(
    "3.2.168", "सनाशंसभिक्ष उः",
    "सन्नन्त, आ-पूर्वक शंस् और भिक्ष् से शील अर्थ में उ होता है।",
    senses = setOf(DerivationalMeaning.TACCHILYA),
    affixes = listOf("उ"),
) {
    override fun applies(it: KrtAsk) = it.sanadi == "सन्" || it.sanadi == null && (it.pre == "आङ्" && it.root("शंस्") || it.root("भिक्ष्"))

    override val takesSanadi get() = true
}
