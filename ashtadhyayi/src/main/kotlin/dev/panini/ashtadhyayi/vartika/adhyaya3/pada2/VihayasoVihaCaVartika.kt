package dev.panini.ashtadhyayi.vartika.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 3.2.38: विहंगम, a bird. */
object VihayasoVihaCaVartika : KrtAffixSutra(
    "vartika:3.2.38:vihayaso-viha-ca", "विहायसो विह च",
    "विहायस् उपपद रहते गम् से खच् होता है और विहायस् को विह होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("खच्"),
) {
    override fun applies(it: KrtAsk) = it.up("विहायस्") && it.root("गम्")

    override fun upapadaForm(ask: KrtAsk): String? = "विहम्"
}
