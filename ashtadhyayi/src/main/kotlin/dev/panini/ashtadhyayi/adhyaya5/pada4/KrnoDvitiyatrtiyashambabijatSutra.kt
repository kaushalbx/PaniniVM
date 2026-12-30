package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.4.58 कृञो द्वितीयतृतीयशम्बबीजात् कृषौ: द्वितीया, तृतीया, शम्बा, बीजा. */
object KrnoDvitiyatrtiyashambabijatSutra : TaddhitaAffixSutra(
    "5.4.58", "कृञो द्वितीयतृतीयशम्बबीजात् कृषौ",
    "द्वितीय, तृतीय, शम्ब, बीज से सूत्र के अर्थ में डाच् होता है।",
    setOf(DerivationalMeaning.KRNO_YOGA), listOf("डाच्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("द्वितीय", "तृतीय", "शम्ब", "बीज")
}
