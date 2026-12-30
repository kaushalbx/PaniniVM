package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 3.1.20 पुच्छभाण्डचीवराण्णिङ्: उत्पुच्छयते, संभाण्डयते, संचीवरयते भिक्षुः. */
object PucchabhandacivarannNingSutra : NamadhatuSutra(
    "3.1.20", "पुच्छभाण्डचीवराण्णिङ्",
    "पुच्छ, भाण्ड, चीवर से करने अर्थ में णिङ् होता है।",
    DerivationalMeaning.NAMA_KARANA, "णिङ्",
) {
    override fun takes(stem: String, context: DerivationState) = stem in setOf("पुच्छ", "भाण्ड", "चीवर")
}
