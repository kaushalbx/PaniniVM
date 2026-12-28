package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.36 समि मुष्टौ: सङ्ग्राह, सङ्ग्रह. */
object SamiMushtauSutra : KrtAffixSutra(
    "3.3.36", "समि मुष्टौ",
    "मुट्ठी के विषय में सम्-ग्रह् से घञ् होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("घञ्"),
) {
    override fun applies(it: KrtAsk) = it.pre == "सम्" && it.root("ग्रह्") && it.says(MUSHTI)
}
