package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.24 श्रिणीभुवोऽनुपसर्गे: श्राय, नाय, भाव. */
object ShrinibhuvoAnupasargeSutra : KrtAffixSutra(
    "3.3.24", "श्रिणीभुवोऽनुपसर्गे",
    "उपसर्ग-रहित श्रि, नी, भू से घञ् होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("घञ्"), bars = setOf("3.3.56"),
) {
    override fun applies(it: KrtAsk) = it.pres.isEmpty() && it.upapada == null && it.root("श्रि", "नी", "भू")
}
