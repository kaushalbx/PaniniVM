package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.154 प्राणिरजतादिभ्योऽञ्: कापोत, मायूर, राजत, सैस, लौह; मयट् is an option there too (कपोतमय, लोहमय; Kāśikā on 4.3.143). */
object PranirajatadibhyoAnSutra : TaddhitaAffixSutra(
    "4.3.154", "प्राणिरजतादिभ्योऽञ्",
    "प्राणिवाची और रजतादि से विकार और अवयव में अञ् होता है।",
    setOf(DerivationalMeaning.VIKARA), listOf("अञ्"), vibhasha = true, blocks = setOf("4.3.143"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("कपोत", "मयूर", "तित्तिरि", "रजत", "सीस", "लोह", "उदुम्बर", "नीप", "दारु", "रोहितक", "विभीतक", "पीतदारु", "तीव्रदारु", "त्रिकण्टक", "कण्टकार") || state.says(DerivationalEnvironment.PRANIN)
}
