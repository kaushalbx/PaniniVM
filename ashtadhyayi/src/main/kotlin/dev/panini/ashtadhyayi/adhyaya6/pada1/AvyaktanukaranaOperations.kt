package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.term
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/** Padas the caller marked as the imitation of an inarticulate sound (अव्यक्तानुकरण): a matter of meaning. */
internal fun isAnukarana(state: DerivationState, term: DerivationTerm) =
    state.samjnas.any { it.targetId == term.id && it.samjna == Samjna.AVYAKTANUKARANA }

/**
 * An imitation spoken twice (8.1.4 / 8.1.12 dvirvacana; 8.1.2 तस्य परमाम्रेडितम्): the pada is two identical
 * halves, the second of which is the āmreḍita (पटत्पटत्).
 */
internal fun isAmreditaAnukarana(term: DerivationTerm): Boolean {
    val varnas = term.varnas
    return varnas.size >= 2 && varnas.size % 2 == 0 && varnas.subList(0, varnas.size / 2) == varnas.subList(varnas.size / 2, varnas.size)
}

internal fun isIti(term: DerivationTerm) = term.surface == "इति" && term.varnas.firstOrNull() == Svara.I

internal fun anukaranaItiBoundary(state: DerivationState, sutra: String, amredita: Boolean): Pair<DerivationTerm, DerivationTerm>? {
    if (state.stage == DerivationStage.FINAL) return null
    for (index in 0 until state.terms.lastIndex) {
        val left = state.terms[index]
        val right = state.terms[index + 1]
        if (!isAnukarana(state, left) || !isIti(right)) continue
        if (left.varnas.takeLast(2) != listOf(Svara.A, Vyanjana.TA)) continue
        if (isAmreditaAnukarana(left) != amredita) continue
        if (state.isBlockedAtBoundary(sutra, left.id, right.id)) continue
        return left to right
    }
    return null
}
