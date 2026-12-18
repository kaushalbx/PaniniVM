package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.SupAffix
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.hasCurrentAffix

/** The prathamā/dvitīyā vowel-initial sup before which 6.1.102 would act, after the stem. */
internal fun purvasavarnaBoundary(context: DerivationState): Pair<DerivationTerm, DerivationTerm>? {
    if (context.stage != DerivationStage.IT_PROCESSED && context.stage != DerivationStage.PADA_FORMED) return null
    if (context.terms.size < 2) return null
    val stem = context.terms[context.terms.size - 2]
    val suffix = context.terms.last()
    if (listOf(SupAffix.AU, SupAffix.JAS, SupAffix.AUT, SupAffix.SAS).none(suffix::hasCurrentAffix)) return null
    if (context.isBlockedAtBoundary("6.1.102", stem.id, suffix.id)) return null
    return stem to suffix
}
