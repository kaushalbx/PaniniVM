package dev.panini.ashtadhyayi.vartika.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.2.42: पार्श्व, the ribs together. */
object ParshvaNasVartika : TaddhitaAffixSutra(
    "vartika:4.2.42:parshva-nas", "पर्श्वा णस् वक्तव्यः",
    "पर्शु से समूह अर्थ में णस् होता है।",
    setOf(DerivationalMeaning.SAMUHA), listOf("णस्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("पर्शु")
}
