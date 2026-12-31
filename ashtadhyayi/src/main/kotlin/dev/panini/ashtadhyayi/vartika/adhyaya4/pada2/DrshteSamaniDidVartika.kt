package dev.panini.ashtadhyayi.vartika.adhyaya4.pada2

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*

/** Vārttika on 4.2.7: औशन beside औशनस. */
object DrshteSamaniDidVartika : TaddhitaAffixSutra(
    "vartika:4.2.7:an-va-did", "दृष्टे सामनि अण् वा डिद् भवतीति वक्तव्यम्",
    "दृष्ट साम अर्थ में अण् विकल्प से डित् होता है, और टि का लोप होता है।",
    setOf(DerivationalMeaning.DRSHTA_SAMA), listOf("अण्"), vibhasha = true,
) {
    override fun applies(stem: DerivationTerm, state: DerivationState) = stem.varnas.last() is Vyanjana

    /** What stands from the last vowel on goes before a डित् affix (6.4.143). */
    override fun shape(state: DerivationState, stem: DerivationTerm, affix: DerivationTerm): DerivationState {
        val last = stem.varnas.indexOfLast { it is Svara }
        return state.deleteTermVarnas(stem.id, last, stem.varnas.size - last, sutra)
    }
}
