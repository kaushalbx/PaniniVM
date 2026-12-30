package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.86 द्विगोर्वा: द्विसमीन, द्वैसमिक. */
object DvigorvaSutra : TaddhitaAffixSutra(
    "5.1.86", "द्विगोर्वा",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में ख विकल्प से होता है।",
    setOf(DerivationalMeaning.NIRVRTTA, DerivationalMeaning.ADHISHTADI), listOf("ख"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.DVIGU) && stem.endsWith("समा")
}
