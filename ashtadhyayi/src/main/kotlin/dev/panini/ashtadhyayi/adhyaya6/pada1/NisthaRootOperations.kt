package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.KrtAffix
import dev.panini.derivation.*
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Varna

/**
 * The root [upadesha] standing before a niṣṭhā (क्त, क्तवतु) and not yet replaced by [substitute]. With an upasarga the
 * Kāśikā gives the unreplaced root (प्रस्फायित is 6.1.23's option; प्रप्यान), so only the bare root is taken.
 */
internal fun DerivationState.bareRootBeforeNistha(upadesha: String, substitute: List<Varna>): DerivationTerm? {
    val index = terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" }
    val root = terms.getOrNull(index) ?: return null
    if (root.sourceDhatuId?.let { DhatuPatha.find(it)?.upadesha } != upadesha) return null
    if (root.varnas == substitute) return null
    if (terms.take(index).any { SamjnaAssignment(it.id, Samjna.UPASARGA) in samjnas }) return null
    val affix = terms.drop(index + 1).firstOrNull { it.kind == TermKind.PRATYAYA } ?: return null
    return root.takeIf { affix.matchesAnyAffix(KrtAffix.KTA, KrtAffix.KTAVATU) }
}
