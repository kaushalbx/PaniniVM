package dev.panini.ashtadhyayi.vartika.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 3.1.96: वास्तव्य, a dweller. */
object VasesTavyatKartariVartika : KrtAffixSutra(
    "vartika:3.1.96:vases-tavyat", "वसेस्तव्यत् कर्तरि णिच्च",
    "वस् से कर्ता में तव्यत् होता है और वह णित् माना जाता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("तव्यत्"),
) {
    override fun applies(it: KrtAsk) = it.root("वस्") && it.pres.isEmpty()

    override fun rootForm(ask: KrtAsk): String? = "वास्"
}
