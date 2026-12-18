package dev.panini.ashtadhyayi.adhyaya8.pada4

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.term
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.toVarnas

/*
 * 8.4.20–8.4.25: ṇatva of अन् at the end of a pada and in reduplication, of हन्, and after अन्तर्.
 * Roots are known by their Dhātupāṭha upadeśa (`sourceDhatuId`), never by spelling.
 */

internal fun DerivationTerm.hanRootUpadesha(): String? = sourceDhatuId?.let { DhatuPatha.find(it)?.upadesha }

internal fun DerivationState.hasRoot(upadesha: String) =
    (terms + droppedTerms).any { it.hanRootUpadesha() == upadesha }

/** The न of हन् preceded by अ (ह अ न), after a र्/ष् of [prefix]: 8.4.22–8.4.24. */
internal data class HanNasal(val termId: String, val index: Int, val beforeVam: Boolean, val afterAntar: Boolean)

internal fun hanNasal(state: DerivationState): HanNasal? {
    if (!state.hasRoot("हनँ")) return null
    // Unmerged: a prefix term, then the verb or root term.
    (0 until state.terms.lastIndex).firstNotNullOfOrNull { i ->
        val prefix = state.terms[i]
        val verb = state.terms[i + 1]
        if (verb.hanRootUpadesha() != "हनँ") return@firstNotNullOfOrNull null
        val antar = prefix.upadesha == "अन्तर्"
        val nasal = (2..minOf(3, verb.varnas.lastIndex)).firstOrNull { at ->
            (at == 2 || verb.varnas[0] == Svara.A) && verb.varnas[at] == Vyanjana.NA &&
                verb.varnas[at - 1] == Svara.A && verb.varnas[at - 2] == Vyanjana.HA
        }
        UpasargadAsamasePiSutra.nasalAfterUpasarga(state, prefix, verb, nasal, requireUpasarga = !antar)
            ?.let { at -> classify(verb, at, antar, verb.varnas.getOrNull(at + 1) ?: state.terms.getOrNull(i + 2)?.varnas?.firstOrNull()) }
    }?.let { return it }
    // Merged by a vowel ekādeśa (प्र + अहन् → प्राहन्): the upasarga term carries the verb.
    val word = state.terms.firstOrNull { term -> state.samjnas.any { it.targetId == term.id && it.samjna == Samjna.UPASARGA } }
        ?: return null
    if (state.droppedTerms.none { it.hanRootUpadesha() == "हनँ" }) return null
    val prefixLength = word.upadesha.toVarnas().size
    val trigger = (0 until minOf(prefixLength, word.varnas.size)).lastOrNull {
        word.varnas[it] == Vyanjana.RA || word.varnas[it] == Vyanjana.SSA
    } ?: return null
    val nasal = (trigger + 3..word.varnas.lastIndex).firstOrNull {
        word.varnas[it] == Vyanjana.NA && word.varnas[it - 1] == Svara.A && word.varnas[it - 2] == Vyanjana.HA
    } ?: return null
    if (!word.varnas.subList(trigger + 1, nasal).all(UpasargadAsamasePiSutra::intervenes)) return null
    return classify(word, nasal, false, word.varnas.getOrNull(nasal + 1))
}

internal fun classify(term: DerivationTerm, at: Int, antar: Boolean, next: Varna?): HanNasal? {
    // Before a dental, 8.3.24 has already made the न an anusvāra (प्रहन्ति); a word-final न is padānta (8.4.37).
    if (next == null || next in setOf(Vyanjana.TA, Vyanjana.THA, Vyanjana.DA, Vyanjana.DHA, Vyanjana.NA)) return null
    return HanNasal(term.id, at, next == Vyanjana.VA || next == Vyanjana.MA, antar)
}
