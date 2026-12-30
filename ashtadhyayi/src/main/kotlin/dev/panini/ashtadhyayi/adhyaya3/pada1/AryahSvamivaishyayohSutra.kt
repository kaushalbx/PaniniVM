package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.1.103 अर्यः स्वामिवैश्ययोः: अर्यः; but आर्यो ब्राह्मणः. */
object AryahSvamivaishyayohSutra : KrtAffixSutra(
    "3.1.103", "अर्यः स्वामिवैश्ययोः",
    "स्वामी या वैश्य अर्थ में ऋ से यत् होता है।",
    senses = setOf(DerivationalMeaning.KRTYA),
    affixes = listOf("यत्"),
) {
    override fun applies(it: KrtAsk) = it.root("ऋ") && it.says(DerivationalEnvironment.SVAMI_VAISHYA)
}
