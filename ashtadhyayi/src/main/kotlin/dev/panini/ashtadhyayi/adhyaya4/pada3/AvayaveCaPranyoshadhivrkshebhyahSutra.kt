package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.135 अवयवे च प्राण्योषधिवृक्षेभ्यः: कापोत, मायूर, मौर्व, कारीर. */
object AvayaveCaPranyoshadhivrkshebhyahSutra : TaddhitaAtideshaSutra(
    "4.3.135", "अवयवे च प्राण्योषधिवृक्षेभ्यः",
    "सूत्र में कहे शब्दों में यह अर्थ दूसरे अर्थ के समान माना जाता है।",
    setOf(DerivationalMeaning.AVAYAVA_ARTHA), DerivationalMeaning.VIKARA,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = listOf(DerivationalEnvironment.PRANIN, DerivationalEnvironment.OSHADHI, DerivationalEnvironment.VRKSHA).any(state::says)
}
