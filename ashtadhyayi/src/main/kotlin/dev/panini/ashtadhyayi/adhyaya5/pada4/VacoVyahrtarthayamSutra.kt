package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.4.35 वाचो व्याहृतार्थायाम्: वाचिक, a message by word of mouth. */
object VacoVyahrtarthayamSutra : TaddhitaAffixSutra(
    "5.4.35", "वाचो व्याहृतार्थायाम्",
    "वाच् से सन्देश के अर्थ में ठक् होता है।",
    setOf(DerivationalMeaning.VYAHRTARTHA), listOf("ठक्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("वाच्")
}
