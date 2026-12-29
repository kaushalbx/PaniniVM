package dev.panini.ashtadhyayi.adhyaya5.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.2.75 पार्श्वेनान्विच्छति: पार्श्वक, who works by crooked means. */
object ParshvenanvicchatiSutra : TaddhitaAffixSutra(
    "5.2.75", "पार्श्वेनान्विच्छति",
    "पार्श्व से उससे चाहने वाले के अर्थ में कन् होता है।",
    setOf(DerivationalMeaning.ANVICCHATI), listOf("कन्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("पार्श्व")
}
