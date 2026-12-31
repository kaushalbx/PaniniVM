package dev.panini.ashtadhyayi.vartika.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.2.122: शीतालु, उष्णालु, तृप्रालु, one who cannot bear cold, heat, pain. */
object ShitoshnatrprebhyahAlucVartika : TaddhitaAffixSutra(
    "vartika:5.2.122:shita-ushna-trprebhyah", "शीतोष्णतृप्रेभ्यस्तन्न सहत इत्यालुज् वक्तव्यः",
    "शीत, उष्ण और तृप्र से उसे न सहने वाले के अर्थ में आलुच् होता है।",
    setOf(DerivationalMeaning.ASAHA), listOf("आलुच्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("शीत", "उष्ण", "तृप्र")
}
