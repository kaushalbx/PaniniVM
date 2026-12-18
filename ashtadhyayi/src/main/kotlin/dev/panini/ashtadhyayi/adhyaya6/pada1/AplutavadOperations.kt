package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.SamjnaAssignment
import dev.panini.derivation.term
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara

internal fun hasSamjna(state: DerivationState, term: DerivationTerm, samjna: Samjna) =
    state.samjnas.any { it.targetId == term.id && it.samjna == samjna }

/** Pluta and not pragṛhya: a pragṛhya keeps its prakṛtibhāva and audible pluti (Kāśikā: अग्नी३ इति, वायू३ इति). */
internal fun plutaBoundary(state: DerivationState, accept: (DerivationTerm, DerivationTerm) -> Boolean): DerivationTerm? {
    if (state.stage == DerivationStage.FINAL) return null
    for (index in 0 until state.terms.lastIndex) {
        val left = state.terms[index]
        val right = state.terms[index + 1]
        if (!hasSamjna(state, left, Samjna.Phono.PLUTA) || hasSamjna(state, left, Samjna.PRAGRHYA)) continue
        if (right.varnas.firstOrNull() !is Svara || !accept(left, right)) continue
        return left
    }
    return null
}

internal fun DerivationState.asNonPluta(term: DerivationTerm) =
    copy(samjnas = samjnas - SamjnaAssignment(term.id, Samjna.Phono.PLUTA))
