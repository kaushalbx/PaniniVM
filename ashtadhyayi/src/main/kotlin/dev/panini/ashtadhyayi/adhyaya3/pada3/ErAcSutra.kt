package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.56 एरच्: चय, जय, क्षय. */
object ErAcSutra : KrtAffixSutra(
    "3.3.56", "एरच्",
    "इ-वर्णान्त धातु से भाव और अकर्ता कारक में अच् होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("अच्"),
) {
    override fun applies(it: KrtAsk) = it.endsInI
}
