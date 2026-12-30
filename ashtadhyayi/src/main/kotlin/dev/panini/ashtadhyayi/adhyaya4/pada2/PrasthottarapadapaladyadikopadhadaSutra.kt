package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.110 प्रस्थोत्तरपदपलद्यादिकोपधादण्: माद्रीप्रस्थ, पालद, पारिषद, नैलीनक. */
object PrasthottarapadapaladyadikopadhadaSutra : TaddhitaAffixSutra(
    "4.2.110", "प्रस्थोत्तरपदपलद्यादिकोपधादण्",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में अण् होता है।",
    TaddhitaArtha.shaishika, listOf("अण्"), blocks = setOf("4.2.122", "4.2.109", "4.2.123", "4.2.117", "4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.inGana(107) || (stem.endsWith("प्रस्थ") || stem.isKopadha()) && state.says(DerivationalEnvironment.UDICYA)
}
