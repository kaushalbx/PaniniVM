package dev.panini.ashtadhyayi.vartika.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.1.111: पुण्याहवाचनम्, a rite whose purpose is that. */
object PunyahavacanadibhyoLugVartika : TaddhitaLukSutra(
    "vartika:5.1.111:punyahavacanadibhyo-luk", "पुण्याहवाचनादिभ्यो लुग् वक्तव्यः",
    "पुण्याहवाचन आदि से प्रयोजन अर्थ के प्रत्यय का लुक् होता है।",
    setOf(DerivationalMeaning.PRAYOJANA),
) {
    override fun applies(stem: DerivationTerm, affix: DerivationTerm, state: DerivationState) = stem.isIn("पुण्याहवाचन", "स्वस्तिवाचन", "शान्तिवाचन")
}
