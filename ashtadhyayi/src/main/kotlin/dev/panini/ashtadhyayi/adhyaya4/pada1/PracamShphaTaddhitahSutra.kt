package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.17 प्राचां ष्फ तद्धितः: in the eastern teachers' view गार्ग्यायणी; the ष् brings ङीष् by 4.1.41. */
object PracamShphaTaddhitahSutra : StriAffixSutra(
    "4.1.17", "प्राचां ष्फ तद्धितः",
    "पूर्वदेशीय आचार्यों के मत में यञन्त से ष्फ होता है और वह तद्धित है।",
    "ष्फ", blocks = setOf("4.1.4", "4.1.16", "4.1.63", "4.1.75"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        stem.madeWith("यञ्") && state.says(DerivationalEnvironment.GOTRA)
}
