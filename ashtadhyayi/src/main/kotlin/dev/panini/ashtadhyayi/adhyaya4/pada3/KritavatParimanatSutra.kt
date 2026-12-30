package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.156 क्रीतवत् परिमाणात्: नैष्किक, शत्य, शतिक, साहस्र. */
object KritavatParimanatSutra : TaddhitaAtideshaSutra(
    "4.3.156", "क्रीतवत् परिमाणात्",
    "सूत्र में कहे शब्दों में यह अर्थ दूसरे अर्थ के समान माना जाता है।",
    setOf(DerivationalMeaning.VIKARA), DerivationalMeaning.KRITA, blocks = setOf("4.3.143", "4.3.144"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.PARIMANA_VACANA) || stem.isSankhya()
}
