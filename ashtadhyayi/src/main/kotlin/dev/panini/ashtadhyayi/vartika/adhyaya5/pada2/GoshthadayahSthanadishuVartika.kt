package dev.panini.ashtadhyayi.vartika.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 5.2.29: गोगोष्ठ, महिषीगोष्ठ, the place of the cattle. */
object GoshthadayahSthanadishuVartika : TaddhitaAffixSutra(
    "vartika:5.2.29:goshthadayah", "गोष्ठादयः स्थानादिषु पशुनामादिभ्य उपसंख्यानम्",
    "पशु के नाम से उसके स्थान के अर्थ में गोष्ठच् होता है।",
    setOf(DerivationalMeaning.PASHU_STHANA), listOf("गोष्ठच्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("गो", "महिषी")
}
