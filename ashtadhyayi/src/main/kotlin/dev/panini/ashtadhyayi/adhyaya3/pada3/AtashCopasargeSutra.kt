package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.106 आतश्चोपसर्गे: प्रदा, उपदा, उपधा. */
object AtashCopasargeSutra : KrtAffixSutra(
    "3.3.106", "आतश्चोपसर्गे",
    "उपसर्ग-पूर्वक आकारान्त से स्त्रीलिङ्ग में अङ् होता है।",
    senses = setOf(DerivationalMeaning.STRI_BHAVA),
    affixes = listOf("अङ्"),
) {
    override fun applies(it: KrtAsk) = (it.pres.isNotEmpty() || it.up("श्रत्", "अन्तर्")) && it.endsInA && !it.nic
}
