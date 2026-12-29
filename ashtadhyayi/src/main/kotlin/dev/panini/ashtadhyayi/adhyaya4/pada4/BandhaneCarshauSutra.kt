package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.4.96 बन्धने चर्षौ: हृद्य. */
object BandhaneCarshauSutra : TaddhitaAffixSutra(
    "4.4.96", "बन्धने चर्षौ",
    "हृदय से बाँधने वाले मन्त्र के अर्थ में यत् होता है।",
    setOf(DerivationalMeaning.BANDHANA_MANTRA), listOf("यत्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("हृदय")
}
