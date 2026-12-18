package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.core.SupAffix
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/** Āp here is the Sup pratyāhāra beginning at instrumental ṭā, not feminine āp. */
internal fun idamObliquePair(context: DerivationState): Pair<DerivationTerm, DerivationTerm>? {
    val suffix = context.terms.lastOrNull() ?: return null
    val source = suffix.sourceSupAffix ?: return null
    if (source.ordinal < SupAffix.TA.ordinal || suffix.itProcessingPending ||
        suffix.itDesignations.isNotEmpty() || suffix.deferredItDesignations.isNotEmpty()) return null
    // In the sarvanāman genitive plural, suṭ first establishes the actual
    // consonant-initial suffix on which the prefix operation depends.
    if (source == SupAffix.AM_6 && context.droppedTerms.none {
        it.createdBySutra == "7.1.52" && it.mergedIntoTermId == suffix.id
    }) return null
    val stem = context.terms.getOrNull(context.terms.lastIndex - 1) ?: return null
    if (stem.upadesha != "इदम्" || Vyanjana.KA in stem.varnas || stem.pendingBaseComposition != null) return null
    if (stem.varnas.take(2) != listOf(Svara.I, Vyanjana.MA)) return null
    if (context.substitutions.none { it.targetId == stem.id && it.sutra == "7.2.109" }) return null
    return stem to suffix
}
