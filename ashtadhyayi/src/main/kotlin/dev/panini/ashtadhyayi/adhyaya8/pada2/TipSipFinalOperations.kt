package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.core.TingAffix
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Vyanjana

/**
 * The root that ends the word once 6.1.68 has dropped its तिप् or सिप् (अचकास्, अभिनद्), with which of the two was
 * dropped. 8.2.73–8.2.75 read it.
 */
internal class TipSipFinal(val root: DerivationTerm, val tip: Boolean)

internal fun DerivationState.tipSipFinal(): TipSipFinal? {
    val last = terms.lastOrNull { it.varnas.isNotEmpty() } ?: return null
    if (last.kind != TermKind.DHATU || last.id == "abhyasa") return null
    if (terms.dropWhile { it.id != last.id }.drop(1).any { it.varnas.isNotEmpty() }) return null
    // An ending that has joined the root by sandhi is not dropped: अब्रवीः, अस्तावीः.
    val dropped = droppedTerms.lastOrNull { it.mergedIntoTermId == null && (it.sourceTingAffix == TingAffix.TIP || it.sourceTingAffix == TingAffix.SIP) } ?: return null
    return TipSipFinal(last, dropped.sourceTingAffix == TingAffix.TIP)
}

/** 8.2.73 तिप्यनस्तेः: a root's final स् before a dropped तिप् becomes द्, save in अस्. */
internal fun DerivationState.tipyanasteh(): DerivationTerm? = tipSipFinal()?.takeIf { site ->
    site.tip && site.root.varnas.last() == Vyanjana.SA &&
        site.root.sourceDhatuId?.let { DhatuPatha.find(it)?.upadesha } != "असँ"
}?.root

/** 8.2.74 सिपि धातो रुर्वा: a root's final स् before a dropped सिप् becomes रुँ or द्. */
internal fun DerivationState.sipiDhatoh(): DerivationTerm? = tipSipFinal()?.takeIf { site ->
    !site.tip && site.root.varnas.last() == Vyanjana.SA
}?.root
