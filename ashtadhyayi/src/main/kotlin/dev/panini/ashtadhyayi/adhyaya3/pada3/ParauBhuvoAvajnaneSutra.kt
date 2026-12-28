package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.55 परौ भुवोऽवज्ञाने: परिभाव or परिभव. */
object ParauBhuvoAvajnaneSutra : KrtAffixSutra(
    "3.3.55", "परौ भुवोऽवज्ञाने",
    "तिरस्कार में परि-पूर्वक भू से विकल्प से घञ् होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("घञ्"), vibhasha = true,
) {
    override fun applies(it: KrtAsk) = it.pre == "परि" && it.root("भू") && it.says(AVAJNANA)
}
