package dev.panini.ashtadhyayi.vartika.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.2.60: वायसविद्यिक, गौलक्षणिक, मातृकल्पिक, one who studies or knows that lore. */
object VidyaLakshanaKalpantatVartika : TaddhitaAffixSutra(
    "vartika:4.2.60:vidya-lakshana-kalpantat", "विद्यालक्षणकल्पान्तादिति वक्तव्यम्",
    "विद्या, लक्षण, कल्प अन्त वाले शब्दों से उसे पढ़ता या जानता है अर्थ में ठक् होता है।",
    setOf(DerivationalMeaning.ADHYAYANA_VEDANA), listOf("ठक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.endsWith("विद्या") || stem.endsWith("लक्षण") || stem.endsWith("कल्प")
}
