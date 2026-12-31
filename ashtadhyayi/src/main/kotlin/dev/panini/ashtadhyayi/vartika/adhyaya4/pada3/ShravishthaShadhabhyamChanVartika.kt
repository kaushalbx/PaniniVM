package dev.panini.ashtadhyayi.vartika.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.3.34: श्राविष्ठीय, आषाढीय, born under that star. */
object ShravishthaShadhabhyamChanVartika : TaddhitaAffixSutra(
    "vartika:4.3.34:shravishthashadhabhyam-chan", "श्रविष्ठाषाढाभ्यां छणपि वक्तव्यः",
    "श्रविष्ठा और अषाढा से जात अर्थ में छण् भी होता है।",
    setOf(DerivationalMeaning.JATA), listOf("छण्"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("श्रविष्ठा", "अषाढा", "आषाढा")
}
