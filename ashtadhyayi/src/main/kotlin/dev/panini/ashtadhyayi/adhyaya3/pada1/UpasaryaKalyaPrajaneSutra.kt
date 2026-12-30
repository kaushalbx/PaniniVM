package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 3.1.104 उपसर्या काल्या प्रजने: उपसर्या गौः; otherwise उपसार्या. */
object UpasaryaKalyaPrajaneSutra : KrtAffixSutra(
    "3.1.104", "उपसर्या काल्या प्रजने",
    "गर्भग्रहण का समय होने पर उपपूर्वक सृ से यत् होता है।",
    senses = setOf(DerivationalMeaning.KRTYA),
    affixes = listOf("यत्"),
) {
    override fun applies(it: KrtAsk) = it.root("सृ") && it.pre == "उप" && it.says(DerivationalEnvironment.PRAJANA)
}
