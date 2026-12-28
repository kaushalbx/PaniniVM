package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.183 हलसूकरयोः पुवः: पोत्र. */
object HalasukarayohPuvahSutra : KrtAffixSutra(
    "3.2.183", "हलसूकरयोः पुवः",
    "हल और सूकर के मुख अर्थ में पू से करण में ष्ट्रन् होता है।",
    senses = setOf(DerivationalMeaning.KARANA_ARTHA),
    affixes = listOf("ष्ट्रन्"),
) {
    override fun applies(it: KrtAsk) = it.root("पू") && it.says(HALA_SUKARA)
}
