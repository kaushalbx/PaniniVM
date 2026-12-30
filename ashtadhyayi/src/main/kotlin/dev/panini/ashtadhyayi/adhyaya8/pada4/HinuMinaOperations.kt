package dev.panini.ashtadhyayi.adhyaya8.pada4

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.toVarnas

internal fun DerivationTerm.hinuRootUpadesha(): String? = sourceDhatuId?.let { DhatuPatha.find(it)?.upadesha }

/** A verb form with अट् that 6.1.101 has joined to its upasarga (प्र + अनयत् → प्रानयत्): the one word they are now, and where its root begins. */
internal data class JoinedVerb(val word: DerivationTerm, val verb: DerivationTerm, val rootAt: Int)

internal fun joinedVerb(state: DerivationState): JoinedVerb? {
    val word = state.terms.firstOrNull { term -> state.samjnas.any { it.targetId == term.id && it.samjna == Samjna.UPASARGA } } ?: return null
    val verb = state.droppedTerms.lastOrNull { it.sourceDhatuId != null } ?: return null
    val prefix = word.upadesha.toVarnas()
    if (prefix.none { it == Vyanjana.RA || it == Vyanjana.SSA } || word.varnas.size <= prefix.size) return null
    // The joined vowel stands where the upasarga ended.
    return JoinedVerb(word, verb, prefix.size)
}

/** The न at [nasal] of the joined word, if only sounds of 8.4.2 stand between it and the upasarga's र् or ष्. */
internal fun JoinedVerb.nasalInReach(nasal: Int?): Int? = nasal?.takeIf { at ->
    val trigger = (0 until rootAt).last { word.varnas[it] == Vyanjana.RA || word.varnas[it] == Vyanjana.SSA }
    word.varnas.getOrNull(at) == Vyanjana.NA && word.varnas.subList(trigger + 1, at).all(UpasargadAsamasePiSutra::intervenes)
}
