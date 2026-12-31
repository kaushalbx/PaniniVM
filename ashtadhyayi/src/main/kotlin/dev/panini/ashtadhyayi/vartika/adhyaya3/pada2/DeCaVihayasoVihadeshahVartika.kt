package dev.panini.ashtadhyayi.vartika.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 3.2.38: विहग, a bird: विहायस् is विह before it. */
object DeCaVihayasoVihadeshahVartika : KrtAffixSutra(
    "vartika:3.2.38:de-ca-vihayasah", "डे च विहायसो विहादेशो वक्तव्यः",
    "विहायस् उपपद रहते गम् से ड होता है और विहायस् को विह होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("ड"),
) {
    override fun applies(it: KrtAsk) = it.up("विहायस्") && it.root("गम्")

    override fun upapadaForm(ask: KrtAsk): String? = "विह"
}
