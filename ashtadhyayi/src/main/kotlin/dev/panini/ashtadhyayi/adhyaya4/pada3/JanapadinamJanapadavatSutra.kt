package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.100 जनपदिनां जनपदवत् सर्वं जनपदेन समानशब्दानां बहुवचने: आङ्गक, वाङ्गक, पौण्ड्रक. */
object JanapadinamJanapadavatSutra : TaddhitaAtideshaSutra(
    "4.3.100", "जनपदिनां जनपदवत् सर्वं जनपदेन समानशब्दानां बहुवचने",
    "सूत्र में कहे शब्दों में यह अर्थ दूसरे अर्थ के समान माना जाता है।",
    setOf(DerivationalMeaning.BHAKTI), DerivationalMeaning.TASYEDAM, setOf(DerivationalEnvironment.JANAPADA_DESHA), blocks = setOf("4.3.99"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.JANAPADA_KSHATRIYA)
}
