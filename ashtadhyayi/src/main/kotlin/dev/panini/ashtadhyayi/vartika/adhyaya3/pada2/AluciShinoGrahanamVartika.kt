package dev.panini.ashtadhyayi.vartika.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 3.2.158: शयालु. */
object AluciShinoGrahanamVartika : KrtAffixSutra(
    "vartika:3.2.158:aluci-shino-grahanam", "आलुचि शीङो ग्रहणं कर्तव्यम्",
    "शीङ् से भी शील अर्थ में आलुच् होता है।",
    senses = setOf(DerivationalMeaning.TACCHILYA),
    affixes = listOf("आलुच्"),
) {
    override fun applies(it: KrtAsk) = it.pres.isEmpty() && it.upapada == null && it.upadesha == "शीङ्"
}
