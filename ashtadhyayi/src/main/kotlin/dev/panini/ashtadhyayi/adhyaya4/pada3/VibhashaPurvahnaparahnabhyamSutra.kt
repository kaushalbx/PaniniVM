package dev.panini.ashtadhyayi.adhyaya4.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 4.3.24 विभाषा पूर्वाह्णापराह्णाभ्याम्: पूर्वाह्णेतन, पौर्वाह्णिक, अपराह्णेतन, आपराह्णिक. */
object VibhashaPurvahnaparahnabhyamSutra : TaddhitaAffixSutra(
    "4.3.24", "विभाषा पूर्वाह्णापराह्णाभ्याम्",
    "पूर्वाह्ण, अपराह्ण से सूत्र के अर्थ में ट्युल् विकल्प से होता है।",
    TaddhitaArtha.shaishika, listOf("ट्युल्"), vibhasha = true, blocks = setOf("4.2.114", "4.3.11"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("पूर्वाह्ण", "अपराह्ण")

    /** 6.3.17 घकालतनेषु कालनाम्नः: the locative stays. 4.3.23 gives तुट्. */
    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = state.stemGains(stem, dev.panini.shiksha.Svara.E, dropping = 1)
}
