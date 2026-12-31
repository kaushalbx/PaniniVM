package dev.panini.ashtadhyayi.vartika.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.3.60: वृकाजिन, सिंहाजिन, the affix gone. */
object AjinantacCaVartika : TaddhitaLukSutra(
    "vartika:4.3.60:ajinantac-ca", "अजिनान्ताच्च",
    "अजिन से अन्त होने वाले शब्द से भव अर्थ के प्रत्यय का लुक् होता है।",
    setOf(DerivationalMeaning.TATRA_BHAVA),
) {
    override fun applies(stem: DerivationTerm, affix: DerivationTerm, state: DerivationState) = stem.endsWith("आजिन")
}
