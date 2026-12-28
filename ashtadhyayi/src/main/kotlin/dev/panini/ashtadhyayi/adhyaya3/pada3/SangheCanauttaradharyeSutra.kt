package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.42 सङ्घे चानौत्तराधर्ये: भिक्षुनिकाय. */
object SangheCanauttaradharyeSutra : KrtAffixSutra(
    "3.3.42", "सङ्घे चानौत्तराधर्ये",
    "ऊपर-नीचे न हों ऐसे प्राणि-समूह में चि से घञ् और च् को क् होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("घञ्"), bars = setOf("3.3.56"),
) {
    override fun applies(it: KrtAsk) = it.root("चि") && it.says(SANGHA)

    override fun rootForm(ask: KrtAsk): String? = "कि"
}
