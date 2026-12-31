package dev.panini.ashtadhyayi.vartika.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.3.58: बाह्य, दैव्य, as पाञ्चजन्य. */
object BahirDevaPancajanebhyahVartika : TaddhitaAffixSutra(
    "vartika:4.3.58:bahir-deva-pancajanebhyah", "बहिर्देवपञ्चजनेभ्यश्चेति वक्तव्यम्",
    "बहिस् और देव से तत्र भव अर्थ में ञ्य होता है।",
    setOf(DerivationalMeaning.TATRA_BHAVA), listOf("ञ्य"), blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("बहिस्", "देव")

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = when {
        stem.isIn("बहिस्") -> state.stemBecomes(stem, "बह")
        else -> state
    }
}
