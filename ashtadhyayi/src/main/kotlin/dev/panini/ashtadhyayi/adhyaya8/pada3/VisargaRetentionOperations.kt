package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.shiksha.Ayogavaha
import dev.panini.shiksha.Varna

internal data class VisargaBoundary(val left: DerivationTerm, val right: DerivationTerm, val following: List<Varna>)

/** Written visarga is already explicit; no underlying s/r origin is inferred. */
internal fun visargaBoundaries(context: DerivationState): Sequence<VisargaBoundary> = sequence {
    for ((index, left) in context.terms.withIndex()) {
        if (left.varnas.lastOrNull() != Ayogavaha.VISARGA) continue
        val followingTerms = context.terms.drop(index + 1)
        val right = followingTerms.firstOrNull { it.varnas.isNotEmpty() } ?: continue
        val following = followingTerms.asSequence().flatMap { it.varnas.asSequence() }.take(2).toList()
        yield(VisargaBoundary(left, right, following))
    }
}
