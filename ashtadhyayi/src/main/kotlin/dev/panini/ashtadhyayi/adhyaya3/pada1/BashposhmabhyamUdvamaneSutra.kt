package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.1.16 बाष्पोष्मभ्यामुद्वमने: बाष्पायते, ऊष्मायते; फेनायते by a vārttika. */
object BashposhmabhyamUdvamaneSutra : NamadhatuSutra(
    "3.1.16", "बाष्पोष्मभ्यामुद्वमने",
    "बाष्प, ऊष्मन् से निकालने अर्थ में क्यङ् होता है।",
    DerivationalMeaning.UDVAMANA, "क्यङ्",
) {
    override fun takes(stem: String, context: DerivationState) = stem in setOf("बाष्प", "ऊष्मन्", "फेन")
}
