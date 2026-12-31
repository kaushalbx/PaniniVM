package dev.panini.ashtadhyayi.vartika.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 3.3.125: आखर. */
object KhanerDarahVartika : KrtAffixSutra(
    "vartika:3.3.125:khaner-darah", "डरो वक्तव्यः",
    "आ-खन् से करण और अधिकरण में डर होता है।",
    senses = setOf(DerivationalMeaning.KARANA_ARTHA, DerivationalMeaning.ADHIKARANA_ARTHA),
    affixes = listOf("डर"), bars = setOf("3.3.121"),
) {
    override fun applies(it: KrtAsk) = it.pre == "आङ्" && it.root("खन्")

    /** Before a डित् affix the टि goes (6.4.143). */
    override fun rootForm(ask: KrtAsk): String? = "ख्"
}
