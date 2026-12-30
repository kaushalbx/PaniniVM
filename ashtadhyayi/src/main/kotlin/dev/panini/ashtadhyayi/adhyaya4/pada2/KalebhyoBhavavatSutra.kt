package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.34 कालेभ्यो भववत्: मासिक, सांवत्सरिक, वासन्त, प्रावृषेण्य. */
object KalebhyoBhavavatSutra : TaddhitaAtideshaSutra(
    "4.2.34", "कालेभ्यो भववत्",
    "सूत्र में कहे शब्दों में यह अर्थ दूसरे अर्थ के समान माना जाता है।",
    setOf(DerivationalMeaning.DEVATA), DerivationalMeaning.TATRA_BHAVA,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.KALA_VACANA) || state.says(DerivationalEnvironment.KALAVRTTI)
}
