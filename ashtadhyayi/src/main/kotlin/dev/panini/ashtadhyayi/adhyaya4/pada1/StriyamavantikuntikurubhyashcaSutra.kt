package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.176 स्त्रियामवन्तिकुन्तिकुरुभ्यश्च: अवन्ति, कुन्ति, कुरु, आवन्त्य. */
object StriyamavantikuntikurubhyashcaSutra : TaddhitaLukSutra(
    "4.1.176", "स्त्रियामवन्तिकुन्तिकुरुभ्यश्च",
    "सूत्र में कहे शब्दों के बाद आए तद्धित का लुक् या लुप् होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA),
) {
    override fun applies(stem: DerivationTerm, affix: DerivationTerm, state: DerivationState) = stem.isIn("अवन्ति", "कुन्ति", "कुरु") && state.hasSamjna(affix, dev.panini.shiksha.Samjna.TADRAJA) && state.says(DerivationalEnvironment.STRI_APATYA)
}
