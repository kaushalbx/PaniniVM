package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.137 संज्ञायां मन्माभ्याम्: प्रथिमिन्, दामिन्, होमिन्, सोमिन्. */
object SamjnayamManmabhyamSutra : TaddhitaAffixSutra(
    "5.2.137", "संज्ञायां मन्माभ्याम्",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में इनि होता है।",
    setOf(DerivationalMeaning.MATVARTHA), listOf("इनिँ"), blocks = setOf("5.2.115"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.SAMJNA) && (stem.endsWith("मन्") || stem.endsWith("म"))
}
