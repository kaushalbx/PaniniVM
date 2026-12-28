package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.137 णेश्छन्दसि: धारयिष्णु, पारयिष्णु. */
object NeshChandasiSutra : KrtAffixSutra(
    "3.2.137", "णेश्छन्दसि",
    "छन्द में ण्यन्त से शील अर्थ में इष्णुच् होता है।",
    senses = setOf(DerivationalMeaning.TACCHILYA),
    affixes = listOf("इष्णुच्"),
) {
    override fun applies(it: KrtAsk) = it.nic && it.says(CHANDAS)
}
