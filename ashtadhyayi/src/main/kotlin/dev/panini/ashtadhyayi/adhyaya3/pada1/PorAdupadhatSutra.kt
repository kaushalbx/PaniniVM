package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.1.98 पोरदुपधात्: शप्यम्, लभ्यम्; but पाक्यम्, कोप्यम्, आप्यम्. */
object PorAdupadhatSutra : KrtAffixSutra(
    "3.1.98", "पोरदुपधात्",
    "पवर्गान्त अकारोपध धातु से यत् होता है।",
    senses = setOf(DerivationalMeaning.KRTYA),
    affixes = listOf("यत्"),
) {
    override fun applies(it: KrtAsk) = !it.nic && it.endsInPu && it.hasA && it.id !in GadamadacaraSutra.ids
}
