package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.isPadaFinalVarna
import dev.panini.shiksha.Vyanjana

internal data class HaClusterBoundary(val left: DerivationTerm, val right: DerivationTerm)

/** Immediate h + nasal cluster, not h followed by an intervening vowel. */
internal fun haClusterBoundary(state: DerivationState, nasal: Vyanjana): HaClusterBoundary? {
    for ((index, left) in state.terms.withIndex()) {
        if (left.varnas.lastOrNull() != Vyanjana.MA ||
            !state.isPadaFinalVarna(left, left.varnas.lastIndex)) continue
        val following = state.terms.drop(index + 1).filter { it.varnas.isNotEmpty() }
        val right = following.firstOrNull() ?: continue
        if (state.isBlockedAtBoundary("8.3.23", left.id, right.id)) continue
        val sounds = following.asSequence().flatMap { it.varnas.asSequence() }.take(2).toList()
        if (sounds == listOf(Vyanjana.HA, nasal)) return HaClusterBoundary(left, right)
    }
    return null
}
