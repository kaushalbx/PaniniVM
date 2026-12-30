package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.1.144 गेहे कः: गृहं वेश्म, गृहा दाराः. */
object GeheKahSutra : KrtAffixSutra(
    "3.1.144", "गेहे कः",
    "घर अर्थ में ग्रह् से क होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("क"),
) {
    override fun applies(it: KrtAsk) = it.root("ग्रह्") && it.says(DerivationalEnvironment.GEHA)
}
