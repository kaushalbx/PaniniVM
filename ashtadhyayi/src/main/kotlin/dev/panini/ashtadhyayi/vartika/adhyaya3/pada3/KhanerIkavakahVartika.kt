package dev.panini.ashtadhyayi.vartika.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 3.3.125: आखनिकवक. */
object KhanerIkavakahVartika : KrtAffixSutra(
    "vartika:3.3.125:khaner-ikavakah", "इकवको वक्तव्यः",
    "आ-खन् से करण और अधिकरण में इकवक होता है।",
    senses = setOf(DerivationalMeaning.KARANA_ARTHA, DerivationalMeaning.ADHIKARANA_ARTHA),
    affixes = listOf("इकवक"), bars = setOf("3.3.121"),
) {
    override fun applies(it: KrtAsk) = it.pre == "आङ्" && it.root("खन्")
}
