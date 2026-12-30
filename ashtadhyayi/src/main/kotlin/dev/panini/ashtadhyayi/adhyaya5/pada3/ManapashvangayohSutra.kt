package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.51 मानपश्वङ्गयोः कन्लुकौ च: षष्ठक, षाष्ठ, षष्ठ, अष्टम, आष्टम. */
object ManapashvangayohSutra : TaddhitaAffixSutra(
    "5.3.51", "मानपश्वङ्गयोः कन्लुकौ च",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में कन् और ञ और अन् होता है।",
    setOf(DerivationalMeaning.PURANA_BHAGA), listOf("कन्", "ञ", "अन्"), blocks = setOf("5.3.50"), lukToo = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("षष्ठ") && state.says(DerivationalEnvironment.MANA) || stem.isIn("अष्टम") && state.says(DerivationalEnvironment.PASHVANGA)

    override fun affixesFor(stem: DerivationTerm, state: DerivationState) = listOf(*(if (stem.isIn("षष्ठ")) arrayOf("कन्", "ञ", "अन्") else arrayOf("ञ", "अन्")))

    override fun loses(affix: DerivationTerm) = affix.upadesha == "ञ"
}
