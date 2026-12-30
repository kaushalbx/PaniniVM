package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.91 वत्सरान्ताच्छश्छन्दसि: इद्वत्सरीय, इदावत्सरीय. */
object VatsarantacchashchandasiSutra : TaddhitaAffixSutra(
    "5.1.91", "वत्सरान्ताच्छश्छन्दसि",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में छ होता है।",
    setOf(DerivationalMeaning.NIRVRTTA, DerivationalMeaning.ADHISHTADI), listOf("छ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.endsWith("वत्सर") && state.says(DerivationalEnvironment.CHANDAS)
}
