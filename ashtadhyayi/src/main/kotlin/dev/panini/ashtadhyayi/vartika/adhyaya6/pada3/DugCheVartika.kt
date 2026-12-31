package dev.panini.ashtadhyayi.vartika.adhyaya6.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*

/** Vārttika on 6.3.99: अन्यदीय; अन्यत्कारकम् is in [DugAvisheshenaKarakeVartika]. */
object DugCheVartika : TaddhitaAffixSutra(
    "vartika:6.3.99:duk-che", "दुगागमोऽविशेषेण वक्तव्यः कारकच्छयोः",
    "छ परे अन्य को सब विभक्तियों में दुक् आगम होता है।",
    TaddhitaArtha.shaishika, listOf("छ"),
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.isIn("अन्य")
    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm) = state.stemBecomes(stem, "अन्यद्")
}
