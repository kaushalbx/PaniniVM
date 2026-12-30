package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.138 मये च: सोम्य. */
object MayeCaSutra : TaddhitaAffixSutra(
    "4.4.138", "मये च",
    "सोम से सूत्र के अर्थ में य होता है।",
    setOf(DerivationalMeaning.TATAH_AGATA, DerivationalMeaning.VIKARA, DerivationalMeaning.PRAKRTAVACANA), listOf("य"), blocks = setOf("4.3.143"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("सोम") && state.says(DerivationalEnvironment.CHANDAS)
}
