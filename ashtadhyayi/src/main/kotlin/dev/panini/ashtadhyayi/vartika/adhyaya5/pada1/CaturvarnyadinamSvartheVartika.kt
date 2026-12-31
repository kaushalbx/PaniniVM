package dev.panini.ashtadhyayi.vartika.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.1.124: the word means what its stem means: चातुर्वर्ण्य, the four varṇas themselves; त्रैलोक्य, सैन्य, सौख्य. */
object CaturvarnyadinamSvartheVartika : TaddhitaAffixSutra(
    "vartika:5.1.124:caturvarnyadi", "चातुर्वर्ण्यादीनां स्वार्थ उपसंख्यानम्",
    "चतुर्वर्ण आदि से स्वार्थ में ष्यञ् होता है।",
    setOf(DerivationalMeaning.SVARTHA), listOf("ष्यञ्"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        stem.isIn("चतुर्वर्ण", "चतुराश्रम", "त्रिलोक", "त्रिस्वर", "षड्गुण", "सेना", "सन्निधि", "संनिधि", "समीप", "उपमा", "सुख")
}
