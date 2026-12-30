package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.56 न क्रोडादिबह्वचः: कल्याणक्रोडा, सुभगा, and after a member of three vowels or more पृथुजघना, महाललाटा. */
object NaKrodadibahvacahSutra : StriNishedhaSutra(
    "4.1.56", "न क्रोडादिबह्वचः",
    "क्रोडादि और बह्वच् स्वाङ्ग अन्त वाले से ङीष् नहीं होता।",
    forbids = setOf("4.1.54"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        state.says(DerivationalEnvironment.SVANGA) && (stem.headIs("क्रोड", "खुर", "उखा", "बाल", "शफ", "गुद", "घोणा", "भग", "गल") || (stem.compoundHeadUpadesha?.toVarnas()?.count { it is Svara } ?: 0) > 2)
}
