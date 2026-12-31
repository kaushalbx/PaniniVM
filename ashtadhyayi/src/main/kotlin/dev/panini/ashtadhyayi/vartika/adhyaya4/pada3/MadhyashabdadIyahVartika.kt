package dev.panini.ashtadhyayi.vartika.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.3.60: मध्यीय. */
object MadhyashabdadIyahVartika : TaddhitaAffixSutra(
    "vartika:4.3.60:madhyashabdad-iyah", "मध्यशब्दादीयः",
    "मध्य से तत्र भव अर्थ में ईय होता है।",
    setOf(DerivationalMeaning.TATRA_BHAVA), listOf("ईय"), vibhasha = true, blocks = setOf("4.2.114", "4.3.8"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("मध्य") && !state.says(DerivationalEnvironment.SAMPRATIKA)
}
