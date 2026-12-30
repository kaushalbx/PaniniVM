package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.103 द्रोणपर्वतजीवन्तादन्यतरस्याम्: द्रौणायन, द्रौणि, पार्वतायन, पार्वति, जैवन्तायन, जैवन्ति. */
object DronaparvatajivantadanyatarasyamSutra : TaddhitaAffixSutra(
    "4.1.103", "द्रोणपर्वतजीवन्तादन्यतरस्याम्",
    "द्रोण, पर्वत, जीवन्त से सूत्र के अर्थ में फक् विकल्प से होता है।",
    setOf(DerivationalMeaning.GOTRA), listOf("फक्"), vibhasha = true, blocks = setOf("4.1.95", "4.1.92"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("द्रोण", "पर्वत", "जीवन्त")
}
