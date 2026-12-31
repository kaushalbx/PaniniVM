package dev.panini.ashtadhyayi.vartika.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.2.37: गुणग्राम, करणग्राम, a mass of qualities, of instruments. */
object GunadibhyoGramacVartika : TaddhitaAffixSutra(
    "vartika:4.2.37:gunadibhyo-gramac", "गुणादिभ्यो ग्रामज् वक्तव्यः",
    "गुण आदि से समूह अर्थ में ग्रामच् होता है।",
    setOf(DerivationalMeaning.SAMUHA), listOf("ग्रामच्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("गुण", "करण")
}
