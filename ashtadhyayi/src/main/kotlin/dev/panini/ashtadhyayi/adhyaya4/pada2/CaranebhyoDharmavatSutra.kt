package dev.panini.ashtadhyayi.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.2.46 चरणेभ्यो धर्मवत्: काठक, कालापक. */
object CaranebhyoDharmavatSutra : TaddhitaAtideshaSutra(
    "4.2.46", "चरणेभ्यो धर्मवत्",
    "सूत्र में कहे शब्दों में यह अर्थ दूसरे अर्थ के समान माना जाता है।",
    setOf(DerivationalMeaning.SAMUHA), DerivationalMeaning.TASYEDAM,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.CARANA)
}
