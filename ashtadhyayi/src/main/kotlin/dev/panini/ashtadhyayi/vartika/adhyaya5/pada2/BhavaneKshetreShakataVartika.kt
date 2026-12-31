package dev.panini.ashtadhyayi.vartika.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.2.29: इक्षुशाकट, इक्षुशाकिन, मूलशाकट, a field of cane, of radish. */
object BhavaneKshetreShakataVartika : TaddhitaAffixSutra(
    "vartika:5.2.29:bhavane-kshetre", "भवने क्षेत्रे इक्ष्वादिभ्यः शाकटशाकिनौ",
    "इक्षु आदि से उनके खेत के अर्थ में शाकट और शाकिन होते हैं।",
    setOf(DerivationalMeaning.BHAVANA_KSHETRA), listOf("शाकट", "शाकिन"), blocks = setOf("5.2.1"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("इक्षु", "मूल")
}
