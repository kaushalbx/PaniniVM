package dev.panini.ashtadhyayi.adhyaya1.pada1

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.term
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara

/** A completed pada that is a nipāta: the saṃjñā is given (1.4.57 चादयोऽसत्त्वे, 1.4.58 प्रादयः), never read from spelling. */
internal fun nipatas(context: DerivationState): List<DerivationTerm> = context.terms.filter { term ->
    context.samjnas.any { it.targetId == term.id && it.samjna == Samjna.NIPATA } &&
        context.samjnas.none { it.targetId == term.id && it.samjna == Samjna.PRAGRHYA }
}

/** उञ्, the nipāta उ, directly before the pada इति. */
internal fun isUnBeforeIti(context: DerivationState, term: DerivationTerm): Boolean {
    val index = context.terms.indexOf(term)
    return term.varnas == listOf(Svara.U) && context.terms.getOrNull(index + 1)?.surface == "इति"
}
