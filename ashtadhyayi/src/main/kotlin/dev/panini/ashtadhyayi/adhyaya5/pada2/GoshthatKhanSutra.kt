package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.18 गोष्ठात्खञ् भूतपूर्वे: गौष्ठीन, a place that was a cow-pen. */
object GoshthatKhanSutra : TaddhitaAffixSutra(
    "5.2.18", "गोष्ठात्खञ् भूतपूर्वे",
    "गोष्ठ से, जो पहले गोष्ठ था इस अर्थ में खञ् होता है।",
    setOf(DerivationalMeaning.BHUTAPURVA), listOf("खञ्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("गोष्ठ")
}
