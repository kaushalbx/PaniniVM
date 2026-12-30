package dev.panini.ashtadhyayi.adhyaya4.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.1.149 फेश्छ च: यामुन्दायनीय, यामुन्दायनिक. */
object PheshchaCaSutra : TaddhitaAffixSutra(
    "4.1.149", "फेश्छ च",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में छ और ठक् होता है।",
    setOf(DerivationalMeaning.APATYA, DerivationalMeaning.ANANTARA_APATYA), listOf("छ", "ठक्"), blocks = setOf("4.1.122"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.madeWith("फिञ्") && state.says(DerivationalEnvironment.SAUVIRA) && state.says(DerivationalEnvironment.KUTSANA)
}
