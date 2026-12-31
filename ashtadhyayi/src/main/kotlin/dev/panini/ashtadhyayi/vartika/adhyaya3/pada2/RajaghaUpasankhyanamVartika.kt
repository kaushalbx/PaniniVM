package dev.panini.ashtadhyayi.vartika.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 3.2.55: राजघ, a killer of kings. */
object RajaghaUpasankhyanamVartika : KrtAffixSutra(
    "vartika:3.2.55:rajagha", "राजघ उपसंख्यानम्",
    "राजन् उपपद रहते हन् से राजघ निपातन है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("टक्"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.up("राजन्") && it.root("हन्")

    override fun rootForm(ask: KrtAsk): String? = "घ्"
}
