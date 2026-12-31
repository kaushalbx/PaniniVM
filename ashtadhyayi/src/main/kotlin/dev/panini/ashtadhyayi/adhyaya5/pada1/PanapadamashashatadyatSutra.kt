package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.34 पणपादमाषशताद्यत्: द्विपण्य, द्विपाद्य, अध्यर्धमाष्य, द्विशत्य. */
object PanapadamashashatadyatSutra : TaddhitaAffixSutra(
    "5.1.34", "पणपादमाषशताद्यत्",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में यत् होता है।",
    TaddhitaArtha.arhiya, listOf("यत्"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) =
        // After शत the affix is by choice (vārttika on 5.1.35): अध्यर्धशत beside अध्यर्धशत्य.
        !(dev.panini.ashtadhyayi.vartika.VartikaSetting.on && stem.endsWith("शत")) && stem.isAdhyardhaOrDvigu(state) && listOf("पण", "पाद", "माष", "शत").any(stem::endsWith) && !stem.endsWith("कार्षापण")
}
