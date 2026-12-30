package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.132 ख च. */
object KhaCaSutra : TaddhitaAffixSutra(
    "4.4.132", "ख च",
    "वेशोभग, यशोभग से सूत्र के अर्थ में ख होता है।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("ख"), blocks = setOf("5.2.94", "5.2.102", "5.2.103", "5.2.107", "5.2.115", "5.2.121", "5.2.122"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("वेशोभग", "यशोभग") && state.says(DerivationalEnvironment.CHANDAS)
}
