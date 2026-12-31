package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/**
 * 3.3.108 रोगाख्यायां ण्वुल् बहुलम्: प्रवाहिका, विचर्चिका.
 *
 * Vārttikas: `IkShtipauDhatuNirdesheVartika`, `DhatvarthanirdesheNvulVartika`.
 */
object RogakhyayamNvulBahulamSutra : KrtAffixSutra(
    "3.3.108", "रोगाख्यायां ण्वुल् बहुलम्",
    "रोग के नाम में ण्वुल् होता है।",
    senses = setOf(DerivationalMeaning.STRI_BHAVA),
    affixes = listOf("ण्वुल्"), bars = setOf("3.3.103"),
) {
    override fun applies(it: KrtAsk) = it.says(ROGA)
}
