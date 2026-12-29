package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.23 विभाषा फाल्गुनीश्रवणाकार्तिकीचैत्रीभ्यः: फाल्गुनिक, फाल्गुन, श्रावणिक, श्रावण, कार्तिकिक, कार्तिक. */
object VibhashaPhalgunishravanakartikicaiSutra : TaddhitaAffixSutra(
    "4.2.23", "विभाषा फाल्गुनीश्रवणाकार्तिकीचैत्रीभ्यः",
    "फाल्गुनी, श्रवणा, कार्तिकी, चैत्री से प्रकृत अर्थ में ठक् विकल्प से होता है।",
    setOf(DerivationalMeaning.PAURNAMASI), listOf("ठक्"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("फाल्गुनी", "श्रवणा", "कार्तिकी", "चैत्री")
}
