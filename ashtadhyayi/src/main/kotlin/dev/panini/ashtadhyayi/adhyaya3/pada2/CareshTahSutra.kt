package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.16 चरेष्टः: कुरुचर, मद्रचर. */
object CareshTahSutra : KrtAffixSutra(
    "3.2.16", "चरेष्टः",
    "अधिकरण उपपद रहते चर् से ट होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("ट"),
) {
    override fun applies(it: KrtAsk) = it.adhikarana && it.root("चर्")
}
