package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.core.KrtAffix
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.toVarnas

/** A क्विबन्त prātipadika is still its root (क्विबन्ता धातुत्वं न जहति): the tripādī's rules for a root's end read it. */
internal fun DerivationTerm.isKvibanta(): Boolean =
    kind == TermKind.PRATIPADIKA && sourceDhatuId != null && KrtAffix.KVIP.upadesha in sourceSuffixUpadeshas

internal fun DerivationState.kvibantaRoot(): DerivationTerm? = terms.firstOrNull { it.isKvibanta() }

/** Whether [term] ends a pada: nothing sounds after it, or a consonant other than य् of a सुप् (1.4.17) does. */
internal fun DerivationState.endsPadaBeforeSup(term: DerivationTerm): Boolean {
    val next = terms.drop(terms.indexOf(term) + 1).flatMap { it.varnas }.firstOrNull()
    return next == null || next is Vyanjana && next != Vyanjana.YA
}

/** Where the root's own syllable begins in a क्विबन्त stem, which may be a compound (कामदुह्: at दु). */
internal fun DerivationTerm.kvibantaRootStart(): Int? {
    val vowel = varnas.indexOfLast { it is Svara }
    val onset: List<Varna> = sourceDhatuId?.let { DhatuPatha.find(it) }?.derivationalSurface?.toVarnas()?.takeWhile { it is Vyanjana } ?: return null
    return (vowel - onset.size).takeIf { it >= 0 }
}

/** A क्विबन्त root in ह् that ends a pada: 8.2.31, 8.2.32 and 8.2.34 say पदान्ते च. */
internal fun DerivationState.kvibantaHa(): DerivationTerm? =
    (kvibantaRoot() ?: rootlessStem())?.takeIf { it.varnas.lastOrNull() == Vyanjana.HA && endsPadaBeforeSup(it) && it.upadesha != "अनडुह्" }

/** A nominal stem before its own sup whose root the caller did not name (मधुलिह्, मर्मस्पृश्). */
internal fun DerivationState.rootlessStem(): DerivationTerm? = context.rupa.vibhakti?.let {
    terms.firstOrNull { it.kind == TermKind.PRATIPADIKA }?.takeIf { it.sourceDhatuId == null && terms.none { term -> term.kind == TermKind.DHATU } } }

/** दादेः (8.2.32): the root itself, not its compound, begins with द्. */
internal fun DerivationTerm.daIsInitial(): Boolean = kvibantaRootStart()?.let { varnas[it] == Vyanjana.DA } == true

internal fun DerivationTerm.isNah(): Boolean = sourceDhatuId?.let { DhatuPatha.find(it)?.upadesha } == "णहँ"
