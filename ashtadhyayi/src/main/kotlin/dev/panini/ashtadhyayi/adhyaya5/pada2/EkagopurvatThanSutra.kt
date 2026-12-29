package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 5.2.118 एकगोपूर्वाट्ठञ् नित्यम्: ऐकशतिक, गौशतिक, गौसहस्रिक. */
object EkagopurvatThanSutra : TaddhitaAffixSutra(
    "5.2.118", "एकगोपूर्वाट्ठञ् नित्यम्",
    "एक और गो पूर्व वाले अकारान्त से मत्वर्थ में ठञ् नित्य होता है।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("ठञ्"), blocks = setOf("5.2.115"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = listOf("एक", "गो").any { stem.varnas.take(it.toVarnas().size) == it.toVarnas() } && listOf("शत", "सहस्र").any(stem::endsWith)
}
