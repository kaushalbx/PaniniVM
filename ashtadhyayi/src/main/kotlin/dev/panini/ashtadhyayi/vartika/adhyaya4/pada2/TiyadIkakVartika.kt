package dev.panini.ashtadhyayi.vartika.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.2.8: द्वैतीयीक, तार्तीयीक, the same as द्वितीय, तृतीय. */
object TiyadIkakVartika : TaddhitaAffixSutra(
    "vartika:4.2.8:tiyad-ikak", "तीयादीकक् स्वार्थे वा वक्तव्यः",
    "तीय अन्त वाले शब्द से स्वार्थ में ईकक् विकल्प से होता है।",
    setOf(DerivationalMeaning.SVARTHA), listOf("ईकक्"), vibhasha = true, ungoverned = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("द्वितीय", "तृतीय")
}
