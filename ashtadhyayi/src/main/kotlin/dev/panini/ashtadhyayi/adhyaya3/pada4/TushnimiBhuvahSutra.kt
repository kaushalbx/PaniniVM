package dev.panini.ashtadhyayi.adhyaya3.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.4.63 तूष्णीमि भुवः: तूष्णींभूय गतः, तूष्णीं भूत्वा, तूष्णींभावम्. */
object TushnimiBhuvahSutra : KrtAffixSutra(
    "3.4.63", "तूष्णीमि भुवः",
    "तूष्णीम् उपपद रहते भू से क्त्वा और णमुल् होते हैं।",
    senses = setOf(DerivationalMeaning.SAHAKRIYA),
    affixes = listOf("क्त्वा", "णमुल्"),
) {
    override fun applies(it: KrtAsk) = it.root("भू") && it.up("तूष्णीम्")
    /** By 2.2.21 and 2.2.22 with a compound (नीचैःकृत्य, by 7.1.37) and without one (नीचैः कृत्वा). */
    override fun affixesFor(ask: KrtAsk) = listOf("ल्यप्", "क्त्वा", "णमुल्")
}
