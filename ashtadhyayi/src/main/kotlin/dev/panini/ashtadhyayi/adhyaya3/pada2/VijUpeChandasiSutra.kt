package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.73 विजुपे छन्दसि: उपयज्. */
object VijUpeChandasiSutra : KrtAffixSutra(
    "3.2.73", "विजुपे छन्दसि",
    "छन्द में उप-पूर्वक यज् से विच् होता है।",
    senses = setOf(DerivationalMeaning.KARTR),
    affixes = listOf("विच्"),
) {
    override fun applies(it: KrtAsk) = it.pre == "उप" && it.says(CHANDAS) && it.root("यज्")
}
