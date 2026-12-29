package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.29 महेन्द्राद् घाणौ च: महेन्द्रिय, माहेन्द्र, महेन्द्रीय. */
object MahendradGhanauCaSutra : TaddhitaAffixSutra(
    "4.2.29", "महेन्द्राद् घाणौ च",
    "महेन्द्र से प्रकृत अर्थ में घ और अण् और छ होता है।",
    setOf(DerivationalMeaning.DEVATA), listOf("घ", "अण्", "छ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("महेन्द्र")
}
