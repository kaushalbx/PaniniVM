package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.15 चर्मणोऽञ्: वार्ध्र, वारत्र. */
object CarmanonSutra : TaddhitaAffixSutra(
    "5.1.15", "चर्मणोऽञ्",
    "वर्ध्री, वरत्रा से प्रकृत अर्थ में अञ् होता है।",
    setOf(DerivationalMeaning.TADARTHA), listOf("अञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("वर्ध्री", "वरत्रा")
}
