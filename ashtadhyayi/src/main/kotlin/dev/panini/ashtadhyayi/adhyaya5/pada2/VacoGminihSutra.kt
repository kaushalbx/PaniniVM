package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.124 वाचो ग्मिनिः: वाग्ग्मिन्. */
object VacoGminihSutra : TaddhitaAffixSutra(
    "5.2.124", "वाचो ग्मिनिः",
    "वाच् से मत्वर्थ में ग्मिनि होता है।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("ग्मिनिँ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("वाच्")
}
