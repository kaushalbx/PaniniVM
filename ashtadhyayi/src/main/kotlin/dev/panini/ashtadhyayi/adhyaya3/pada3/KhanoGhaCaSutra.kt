package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/**
 * 3.3.125 खनो घ च: आखान.
 *
 * Vārttikas: `KhanerDahVartika`, `KhanerDarahVartika`, `KhanerIkahVartika`, `KhanerIkavakahVartika`.
 */
object KhanoGhaCaSutra : KrtAffixSutra(
    "3.3.125", "खनो घ च",
    "खन् से करण और अधिकरण में घ और घञ् होते हैं।",
    senses = setOf(DerivationalMeaning.KARANA_ARTHA, DerivationalMeaning.ADHIKARANA_ARTHA),
    affixes = listOf("घ", "घञ्"), bars = setOf("3.3.121"),
) {
    override fun applies(it: KrtAsk) = it.pre == "आङ्" && it.root("खन्")
}
