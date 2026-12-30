package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.80 गोत्रादङ्कवत्: औपगवक, नाडायनक, बैद. */
object GotradankavatSutra : TaddhitaAtideshaSutra(
    "4.3.80", "गोत्रादङ्कवत्",
    "सूत्र में कहे शब्दों में यह अर्थ दूसरे अर्थ के समान माना जाता है।",
    setOf(DerivationalMeaning.TATAH_AGATA), DerivationalMeaning.TASYEDAM, setOf(DerivationalEnvironment.SANGHA_ANKA),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.GOTRA) || stem.isGotra()
}
