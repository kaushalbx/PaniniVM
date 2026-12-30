package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.sutra.SutraType

/** 4.1.167 यूनश्च कुत्सायाम्: गार्ग्य, गार्ग्यायण, दाक्षि, दाक्षायण. */
object YunashcaKutsayamSutra : TaddhitaAtideshaSutra(
    "4.1.167", "यूनश्च कुत्सायाम्",
    "सूत्र में कहे शब्दों में यह अर्थ गोत्र माना जाता है, विकल्प से।",
    setOf(DerivationalMeaning.YUVAN_APATYA), DerivationalMeaning.GOTRA, vibhasha = true, blocks = setOf("4.1.94", "4.1.95", "4.1.101"), type = SutraType.SAMJNA,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.KUTSANA)
}
