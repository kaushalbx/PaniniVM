package dev.panini.ashtadhyayi.vartika.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 4.3.60: मुखतीय, पार्श्वतीय; the टि goes as in any indeclinable. */
object MukhaparshvatasorIyahVartika : TaddhitaAffixSutra(
    "vartika:4.3.60:mukha-parshva-tasor-iyah", "मुखपार्श्वशब्दाभ्यां तसन्ताभ्यामीयः प्रत्ययो वक्तव्यः",
    "मुखतस् और पार्श्वतस् से तत्र भव अर्थ में ईय होता है।",
    setOf(DerivationalMeaning.TATRA_BHAVA), listOf("ईय"), blocks = setOf("4.2.114"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("मुखतस्", "पार्श्वतस्")

    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = when {
        stem.isIn("मुखतस्") -> state.stemBecomes(stem, "मुखत")
        stem.isIn("पार्श्वतस्") -> state.stemBecomes(stem, "पार्श्वत")
        else -> state
    }
}
