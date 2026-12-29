package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.37 माथोत्तरपदपदव्यनुपदं धावति: दाण्डमाथिक, पादविक, आनुपदिक. */
object MathottarapadapadavyanupadamSutra : TaddhitaAffixSutra(
    "4.4.37", "माथोत्तरपदपदव्यनुपदं धावति",
    "सूत्र में कहे शब्दों से उस पर दौड़ने वाले के अर्थ में ठक् होता है।",
    setOf(DerivationalMeaning.DHAVATI), listOf("ठक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.endsWith("माथ") || stem.isIn("पदवी", "अनुपद")
}
