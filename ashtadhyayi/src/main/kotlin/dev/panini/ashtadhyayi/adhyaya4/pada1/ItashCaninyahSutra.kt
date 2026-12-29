package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.122 इतश्चानिञः: आत्रेय, नैधेय; not after इञ् (दाक्षायण), and only with two vowels (मारीच). दिति keeps the ण्य of 4.1.85 (दैत्य). */
object ItashCaninyahSutra : TaddhitaAffixSutra(
    "4.1.122", "इतश्चानिञः",
    "इञ्-अन्त से भिन्न, दो स्वर वाले इकारान्त से अपत्य अर्थ में ढक् होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("ढक्"), blocks = setOf("4.1.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.varnas.lastOrNull() == dev.panini.shiksha.Svara.I && stem.varnas.count { it is dev.panini.shiksha.Svara } == 2 && "इञ्" !in stem.sourceSuffixUpadeshas &&
        !DityadityadityapatyuttarapadanNyahSutra.teaches(stem, state)
}
