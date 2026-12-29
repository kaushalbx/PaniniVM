package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.28 तत् प्रत्यनुपूर्वमीपलोमकूलम्: प्रातीपिक, आन्वीपिक, प्रातिलोमिक, आनुलोमिक, प्रातिकूलिक, आनुकूलिक. */
object TatPratyanupurvamipalomakulamSutra : TaddhitaAffixSutra(
    "4.4.28", "तत् प्रत्यनुपूर्वमीपलोमकूलम्",
    "प्रतीप, अन्वीप, प्रतिलोम, अनुलोम आदि से उससे वर्तने वाले के अर्थ में ठक् होता है।",
    setOf(DerivationalMeaning.VARTATE), listOf("ठक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("प्रतीप", "अन्वीप", "प्रतिलोम", "अनुलोम", "प्रतिकूल", "अनुकूल")
}
