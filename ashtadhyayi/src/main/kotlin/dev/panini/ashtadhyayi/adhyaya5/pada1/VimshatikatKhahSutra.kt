package dev.panini.ashtadhyayi.adhyaya5.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** 5.1.32 विंशतिकात् खः: अध्यर्धविंशतिकीन, द्विविंशतिकीन. */
object VimshatikatKhahSutra : TaddhitaAffixSutra(
    "5.1.32", "विंशतिकात् खः",
    "सूत्र में कहे शब्दों से सूत्र के अर्थ में ख होता है।",
    TaddhitaArtha.arhiya, listOf("ख"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isAdhyardhaOrDvigu(state) && stem.endsWith("विंशतिक")
}
