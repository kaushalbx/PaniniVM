package dev.panini.ashtadhyayi.adhyaya5.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.3.113 व्रातच्फञोरस्त्रियाम्: कापोतपाक्य, व्रैहिमत्य, कौञ्जायन्य, ब्राध्नायन्य. */
object VratacphanorastriyamSutra : TaddhitaAffixSutra(
    "5.3.113", "व्रातच्फञोरस्त्रियाम्",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में ञ्य होता है।",
    setOf(DerivationalMeaning.SVARTHA), listOf("ञ्य"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = state.says(DerivationalEnvironment.VRATA_SANGHA) || stem.madeWith("च्फञ्")
}
