package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.2.70 दुहः कब्घश्च: कामदुघ (feminine कामदुघा). */
object DuhahKabSutra : KrtAffixSutra(
    "3.2.70", "दुहः कब्घश्च",
    "सुबन्त उपपद रहते दुह् से कप् और अन्त्य को घ् होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("कप्"),
) {
    override fun applies(it: KrtAsk) = it.upapada != null && it.root("दुह्")

    override fun rootForm(ask: KrtAsk): String? = "दुघ्"
}
