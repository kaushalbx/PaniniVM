package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.core.SupAffix
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.derivation.personalPronounMaparyantaRange

internal fun nominativeTarget(context: DerivationState, original: SupAffix, sutra: String): DerivationTerm? {
    if ("6.4.1" !in context.activeAdhikaras || "7.2.91" !in context.activeAdhikaras) return null
    val stem = context.terms.getOrNull(context.terms.lastIndex - 1) ?: return null
    return stem.takeIf { it.kind == TermKind.PRATIPADIKA && it.personalPronounMaparyantaRange() != null &&
        sutra !in it.establishedBySutras && context.terms.last().sourceSupAffix == original }
}
