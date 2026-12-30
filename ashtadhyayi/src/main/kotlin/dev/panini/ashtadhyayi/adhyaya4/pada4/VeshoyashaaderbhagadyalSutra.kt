package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.131 वेशोयशआदेर्भगाद्यल्: वेशोभग्य, वेशोभगीन, यशोभग्य, यशोभगीन. */
object VeshoyashaaderbhagadyalSutra : TaddhitaAffixSutra(
    "4.4.131", "वेशोयशआदेर्भगाद्यल्",
    "वेशोभग, यशोभग से सूत्र के अर्थ में यल् विकल्प से होता है।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("यल्"), vibhasha = true, blocks = setOf("4.4.132", "5.2.94", "5.2.102", "5.2.103", "5.2.107", "5.2.115", "5.2.121", "5.2.122"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("वेशोभग", "यशोभग") && state.says(DerivationalEnvironment.CHANDAS)
}
