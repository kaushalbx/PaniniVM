package dev.panini.ashtadhyayi.vartika.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 3.1.96: पचेलिम, भिदेलिम. */
object KelimaraUpasankhyanamVartika : KrtAffixSutra(
    "vartika:3.1.96:kelimara", "केलिमर उपसंख्यानम्",
    "धातु से कृत्य अर्थ में केलिमर् होता है।",
    senses = setOf(DerivationalMeaning.KRTYA),
    affixes = listOf("केलिमर्"), vibhasha = true,
) {
    override fun applies(it: KrtAsk) = it.root("पच्", "भिद्")
}
