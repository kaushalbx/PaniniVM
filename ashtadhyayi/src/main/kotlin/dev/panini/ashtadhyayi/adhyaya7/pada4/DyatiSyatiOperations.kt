package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.core.ItMarker
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

internal fun lexicalUpadesha(term: DerivationTerm) =
    term.sourceDhatuId?.let { DhatuPatha.find(it)?.upadesha } ?: term.upadesha

/** The root named by [upadeshas], ending in आ, right before a त-initial kit affix (ति किति, 7.4.40). */
internal fun rootBeforeTiKit(context: DerivationState, upadeshas: Set<String>): DerivationTerm? {
    val index = context.terms.indexOfFirst {
        it.kind == TermKind.DHATU && it.id != "abhyasa" && lexicalUpadesha(it) in upadeshas && it.varnas.lastOrNull() == Svara.AA
    }
    if (index < 0) return null
    val next = context.terms.getOrNull(index + 1) ?: return null
    if (next.itProcessingPending || !next.hasEffectiveMarker(ItMarker.KIT)) return null
    if (next.varnas.firstOrNull() != Vyanjana.TA) return null
    return context.terms[index]
}
