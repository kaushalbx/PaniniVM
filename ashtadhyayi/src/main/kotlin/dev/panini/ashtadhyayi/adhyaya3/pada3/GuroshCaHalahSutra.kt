package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.103 गुरोश्च हलः: ईहा, ऊहा. */
object GuroshCaHalahSutra : KrtAffixSutra(
    "3.3.103", "गुरोश्च हलः",
    "गुरु वाले हलन्त धातु से स्त्रीलिङ्ग में अ होता है।",
    senses = setOf(DerivationalMeaning.STRI_BHAVA),
    affixes = listOf("अ"),
) {
    override fun applies(it: KrtAsk) = it.hasGuruAndHal && !it.nic
}
