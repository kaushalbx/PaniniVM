package dev.panini.ashtadhyayi.adhyaya5.pada4

import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.derivation.term
import dev.panini.shiksha.Samjna

internal fun anukarana(state: DerivationState): DerivationTerm? = state.terms.singleOrNull { it.kind == TermKind.PRATIPADIKA }
    ?.takeIf { term -> state.samjnas.any { it.targetId == term.id && it.samjna == Samjna.AVYAKTANUKARANA } }
