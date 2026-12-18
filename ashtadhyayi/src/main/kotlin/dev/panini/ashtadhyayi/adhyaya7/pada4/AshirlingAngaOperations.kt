package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.core.ItMarker
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.derivation.isAshirling
import dev.panini.dhatupatha.DhatuPatha
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * The root before a यकारादि kit affix that is neither kṛt nor sārvadhātuka (7.4.22 यि क्ङिति, 7.4.25
 * अकृत्सार्वधातुकयोः): here the kit यासुट् of āśīrliṅ (3.4.104) and यक् (3.1.67): क्रियते, श्रूयते, स्मर्यते.
 */
internal fun rootBeforeKitYasut(context: DerivationState): DerivationTerm? {
    val index = context.terms.indexOfFirst {
        (it.upadesha == "यक्" && !it.itProcessingPending) ||
            (context.effectiveContext.isAshirling && it.id == "yasut" && it.hasEffectiveMarker(ItMarker.KIT))
    }
    if (index <= 0) return null
    return context.terms[index - 1].takeIf { it.kind == TermKind.DHATU && it.id != "abhyasa" }
}

internal fun upadeshaOf(root: DerivationTerm) =
    root.sourceDhatuId?.let { DhatuPatha.find(it)?.upadesha } ?: root.upadesha

/** 7.4.29's roots: ऋ (अर्तिः, both ऋ गतौ) and a ऋ-final root that begins with a consonant cluster (स्मृ, ह्वृ). */
internal fun takesArtiGuna(root: DerivationTerm): Boolean {
    val v = root.varnas
    if (v.lastOrNull() != Svara.R) return false
    return (v.size == 1 && upadeshaOf(root) == "ऋ") || (v.size >= 3 && v[0] is Vyanjana && v[1] is Vyanjana)
}
