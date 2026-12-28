package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.149 अनुदात्तेतश्च हलादेः: वर्तन, वर्धन. */
object AnudattetashCaHaladehSutra : KrtAffixSutra(
    "3.2.149", "अनुदात्तेतश्च हलादेः",
    "हलादि अनुदात्तेत् अकर्मक धातु से शील अर्थ में युच् होता है।",
    senses = setOf(DerivationalMeaning.TACCHILYA),
    affixes = listOf("युच्"),
) {
    override fun applies(it: KrtAsk) = it.pres.isEmpty() && it.root("वृत्", "वृध्") // the two the Kāśikā gives; the root list does not record अकर्मक for every root
}
