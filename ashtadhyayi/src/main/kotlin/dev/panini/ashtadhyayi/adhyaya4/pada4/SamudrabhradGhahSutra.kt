package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.118 समुद्राभ्राद् घः: समुद्रिय, अभ्रिय. */
object SamudrabhradGhahSutra : TaddhitaAffixSutra(
    "4.4.118", "समुद्राभ्राद् घः",
    "समुद्र, अभ्र से सूत्र के अर्थ में घ होता है।",
    setOf(DerivationalMeaning.TATRA_BHAVA), listOf("घ"), blocks = setOf("4.4.110"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("समुद्र", "अभ्र") && state.says(DerivationalEnvironment.CHANDAS)
}
