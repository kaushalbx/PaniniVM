package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.101 यञिञोश्च: गार्ग्यायण, वात्स्यायन, दाक्षायण, प्लाक्षायण. */
object YaninoshcaSutra : TaddhitaAffixSutra(
    "4.1.101", "यञिञोश्च",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में फक् होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("फक्"), blocks = setOf("4.1.95", "4.1.92", "4.1.114", "4.1.122"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.madeWith("यञ्", "इञ्")
}
