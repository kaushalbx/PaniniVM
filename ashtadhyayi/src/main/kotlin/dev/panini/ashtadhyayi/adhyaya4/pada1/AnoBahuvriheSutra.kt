package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** 4.1.12 अनो बहुव्रीहेः: a बहुव्रीहि in अन् has no ङीप्: सुपर्वन्, बहुराजन् (बहुराजानौ). */
object AnoBahuvriheSutra : StriNishedhaSutra(
    "4.1.12", "अनो बहुव्रीहेः",
    "अन्नन्त बहुव्रीहि से ङीप् नहीं होता।",
    forbids = setOf("4.1.5"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        stem.varnas.takeLast(2) == listOf(Svara.A, Vyanjana.NA) && state.says(DerivationalEnvironment.BAHUVRIHI)
}
