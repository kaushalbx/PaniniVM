package dev.panini.ashtadhyayi.vartika.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.3.60: अश्वत्थामन्, the affix gone. */
object SthamnoLugVartika : TaddhitaLukSutra(
    "vartika:4.3.60:sthamno-luk", "स्थाम्नो लुग्वक्तव्यः",
    "स्थामन् से अन्त होने वाले शब्द से भव अर्थ के प्रत्यय का लुक् होता है।",
    setOf(DerivationalMeaning.TATRA_BHAVA),
) {
    override fun applies(stem: DerivationTerm, affix: DerivationTerm, state: DerivationState) = stem.endsWith("त्थामन्") || stem.endsWith("स्थामन्")
}
