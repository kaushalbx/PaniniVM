package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.51 अवे ग्रहो वर्षप्रतिबन्धे: अवग्राह or अवग्रह. */
object AveGrahoVarshapratibandheSutra : KrtAffixSutra(
    "3.3.51", "अवे ग्रहो वर्षप्रतिबन्धे",
    "वर्षा रुकने में अव-पूर्वक ग्रह् से विकल्प से घञ् होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("घञ्"), vibhasha = true,
) {
    override fun applies(it: KrtAsk) = it.pre == "अव" && it.root("ग्रह्") && it.says(VARSHA_PRATIBANDHA)
}
