package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.88 ड्वितः क्त्रिः: पक्त्रि, उप्त्रि, कृत्रि. */
object DvitahKtrihSutra : KrtAffixSutra(
    "3.3.88", "ड्वितः क्त्रिः",
    "डु-इत् वाले धातु से क्त्रि होता है; उसके बाद मप् नित्य है (4.4.20)।",
    senses = setOf(DerivationalMeaning.NIRVRTTI),
    affixes = listOf("क्त्रि"),
) {
    override fun applies(it: KrtAsk) = it.upadesha.startsWith("डु")
}
