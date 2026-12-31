package dev.panini.ashtadhyayi.vartika.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 6.1.12: घनाघन. */
object HanterGhatvamCaVartika : KrtAffixSutra(
    "vartika:6.1.12:hanter-ghatvam-ca", "हन्तेर्घत्वं च",
    "अच् होने पर हन् को द्वित्व होता है और घ् होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("अच्"), vibhasha = true,
) {
    override fun applies(it: KrtAsk) = it.pres.isEmpty() && it.upapada == null && it.root("हन्")

    override fun rootForm(ask: KrtAsk): String? = "घनाघन्"
}
