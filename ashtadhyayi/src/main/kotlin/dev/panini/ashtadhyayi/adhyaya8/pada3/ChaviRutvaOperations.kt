package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.isPadaFinalVarna
import dev.panini.pratyahara.Pratyahara
import dev.panini.shiksha.Sthana
import dev.panini.shiksha.Svara
import dev.panini.shiksha.VarnaToken
import dev.panini.shiksha.Vyanjana

internal val prashan = listOf(Vyanjana.PA, Vyanjana.RA, Svara.A, Vyanjana.SHA, Svara.AA, Vyanjana.NA)

/** The co-prescribed 8.3.2/4 operation sees the source of the imminent ru
 * substitution (Kāśikā 8.3.2), before it is superseded by 8.3.7. */
internal fun chaviRutvaTarget(context: DerivationState): DerivationTerm? {
    for (index in 0 until context.terms.lastIndex) {
        val left = context.terms[index]
        val right = context.terms[index + 1]
        if (left.varnas.lastOrNull() != Vyanjana.NA || left.upadeshaVarnas == prashan) continue
        if (!context.isPadaFinalVarna(left, left.varnas.lastIndex)) continue
        if (context.isBlockedAtBoundary("8.3.7", left.id, right.id)) continue // 8.3.8: the न् may stay in a ṛk.
        val first = right.varnas.getOrNull(0) ?: continue
        val second = right.varnas.getOrNull(1) ?: continue
        if (Ashtadhyayi.pratyaharaEngine.contains(Pratyahara.CHAV, first) &&
            Ashtadhyayi.pratyaharaEngine.contains(Pratyahara.AM, second)) return left
    }
    return null
}

internal fun VarnaToken.isAnunasika(): Boolean = nasalized ||
    (varna as? Vyanjana)?.sthana?.contains(Sthana.NASIKA) == true
