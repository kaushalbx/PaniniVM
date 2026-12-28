package dev.panini.ashtadhyayi.adhyaya3.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.derivation.DerivationalEnvironment.*

/** 3.3.41 निवासचितिशरीरोपसमाधानेष्वादेश्च कः: निकाय. */
object NivasacitiShariropasamadhaneshuSutra : KrtAffixSutra(
    "3.3.41", "निवासचितिशरीरोपसमाधानेष्वादेश्च कः",
    "निवास, चिति, शरीर, राशि अर्थ में चि से घञ् और च् को क् होता है।",
    senses = setOf(DerivationalMeaning.BHAVA, DerivationalMeaning.KARAKA_SAMJNA),
    affixes = listOf("घञ्"), bars = setOf("3.3.56"),
) {
    override fun applies(it: KrtAsk) = it.root("चि") && it.says(NIVASA_CITI_SHARIRA)

    override fun rootForm(ask: KrtAsk): String? = "कि"
}
