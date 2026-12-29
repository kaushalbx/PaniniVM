package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.12 द्वैपवैयाघ्रादञ्: द्वैप, वैयाघ्र. */
object DvaipavaiyaghradanSutra : TaddhitaAffixSutra(
    "4.2.12", "द्वैपवैयाघ्रादञ्",
    "द्वैप, वैयाघ्र से प्रकृत अर्थ में अञ् होता है।",
    setOf(DerivationalMeaning.PARIVRTA), listOf("अञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("द्वैप", "वैयाघ्र")
}
