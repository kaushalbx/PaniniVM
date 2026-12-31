package dev.panini.ashtadhyayi.vartika.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.3.60: माध्यन्दिन. */
object MadhyoMadhyamDinanVartika : TaddhitaAffixSutra(
    "vartika:4.3.60:madhyo-madhyam-dinan", "मध्यो मध्यं दिनण् चास्मात्",
    "मध्य से तत्र भव अर्थ में दिनण् होता है और मध्य को मध्यम् आदेश होता है।",
    setOf(DerivationalMeaning.TATRA_BHAVA), listOf("दिनण्"), vibhasha = true, blocks = setOf("4.2.114", "4.3.8"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("मध्य") && !state.says(DerivationalEnvironment.SAMPRATIKA)

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = state.stemBecomes(stem, "मध्यम्")
}
