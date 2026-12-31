package dev.panini.ashtadhyayi.vartika.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 3.2.1: मांसशील, मांसकाम, मांसभक्ष, कल्याणाचार. */
object ShiliKamiBhakshyacaribhyoNahVartika : KrtAffixSutra(
    "vartika:3.2.1:shili-kami-bhakshi-acaribhyo-nah", "शीलिकामिभक्ष्याचरिभ्यो णः",
    "कर्म उपपद रहते शील्, कम्, भक्ष् और आ-चर् से ण होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("ण"),
) {
    override fun applies(it: KrtAsk) = it.karman && (it.root("शील्", "कम्", "भक्ष्") && it.pres.isEmpty() || it.root("चर्") && it.pre == "आङ्")
}
