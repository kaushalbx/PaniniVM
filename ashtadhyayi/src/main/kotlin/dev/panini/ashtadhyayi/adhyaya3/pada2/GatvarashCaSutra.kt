package dev.panini.ashtadhyayi.adhyaya3.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.2.164 गत्वरश्च: गत्वर. */
object GatvarashCaSutra : KrtAffixSutra(
    "3.2.164", "गत्वरश्च",
    "गम् से क्वरप् और म् का लोप निपातन से होता है: गत्वर।",
    senses = setOf(DerivationalMeaning.TACCHILYA),
    affixes = listOf("क्वरप्"),
) {
    override fun applies(it: KrtAsk) = it.pres.isEmpty() && it.root("गम्")

    override fun rootForm(ask: KrtAsk): String? = "गत्"
}
