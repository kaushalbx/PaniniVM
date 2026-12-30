package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.sutra.SutraType

/** 4.1.166 वृद्धस्य च पूजायाम्: गार्ग्यायण, गार्ग्य, दाक्षायण, दाक्षि. */
object VrddhasyaCaPujayamSutra : TaddhitaAtideshaSutra(
    "4.1.166", "वृद्धस्य च पूजायाम्",
    "सूत्र में कहे शब्दों में यह अर्थ युवन् माना जाता है, विकल्प से।",
    setOf(DerivationalMeaning.GOTRA), DerivationalMeaning.YUVAN_APATYA, vibhasha = true, blocks = setOf("4.1.93", "4.1.95", "4.1.101"), type = SutraType.SAMJNA,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isGotra() && state.says(DerivationalEnvironment.PUJA)
}
