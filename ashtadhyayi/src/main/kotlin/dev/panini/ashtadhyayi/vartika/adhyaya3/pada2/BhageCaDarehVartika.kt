package dev.panini.ashtadhyayi.vartika.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 3.2.41: भगन्दर. */
object BhageCaDarehVartika : KrtAffixSutra(
    "vartika:3.2.41:bhage-ca-dareh", "भगे च दारेरिति वक्तव्यम्",
    "भग उपपद रहते ण्यन्त दॄ से खच् होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("खच्"),
) {
    override fun applies(it: KrtAsk) = it.karman && it.up("भग") && it.root("दॄ") && it.nic
}
