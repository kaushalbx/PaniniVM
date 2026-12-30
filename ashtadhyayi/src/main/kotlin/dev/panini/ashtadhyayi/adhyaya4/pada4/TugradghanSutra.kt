package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.115 तुग्राद्घन्: तुग्रिय. */
object TugradghanSutra : TaddhitaAffixSutra(
    "4.4.115", "तुग्राद्घन्",
    "तुग्र से सूत्र के अर्थ में घन् होता है।",
    setOf(DerivationalMeaning.TATRA_BHAVA), listOf("घन्"), blocks = setOf("4.4.110"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("तुग्र") && state.says(DerivationalEnvironment.CHANDAS)
}
