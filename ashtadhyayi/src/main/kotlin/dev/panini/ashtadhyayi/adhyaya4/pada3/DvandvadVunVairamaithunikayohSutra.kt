package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.125 द्वन्द्वाद् वुन् वैरमैथुनिकयोः: काकोलूकक, कुत्सकुशिकक. */
object DvandvadVunVairamaithunikayohSutra : TaddhitaAffixSutra(
    "4.3.125", "द्वन्द्वाद् वुन् वैरमैथुनिकयोः",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में वुन् होता है।",
    setOf(DerivationalMeaning.TASYEDAM), listOf("वुन्"), blocks = setOf("4.2.114", "4.3.126"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.VAIRA_MAITHUNIKA)
}
