package dev.panini.ashtadhyayi.adhyaya8.pada4

import dev.panini.ashtadhyayi.Ashtadhyayi
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.TermKind
import dev.panini.derivation.isPadaFinalVarna
import dev.panini.derivation.term
import dev.panini.pratyahara.Pratyahara
import dev.panini.shiksha.NasalParasavarna
import dev.panini.shiksha.Sthana
import dev.panini.shiksha.Vyanjana
import dev.panini.shiksha.nasalParasavarna

internal data class YarNasalTarget(val term: DerivationTerm, val replacement: NasalParasavarna)

/**
 * A pada-final yar before an anunāsika. With [inPratyaya], only when that anunāsika begins a pratyaya,
 * which is the domain of the vārttika; the following term's kind decides it, never its spelling.
 */
internal fun yarNasalTarget(context: DerivationState, inPratyaya: Boolean): YarNasalTarget? {
    for ((index, term) in context.terms.withIndex()) {
        if (!context.isPadaFinalVarna(term, term.varnas.lastIndex)) continue
        val source = term.phonologicalText.effectiveVarnas.lastOrNull() ?: continue
        if (!Ashtadhyayi.pratyaharaEngine.contains(Pratyahara.YAR, source.varna)) continue
        val replacement = source.varna.nasalParasavarna() ?: continue
        if (source.varna == replacement.varna && source.nasalized == replacement.nasalized) continue
        val followingTerm = context.terms.drop(index + 1)
            .firstOrNull { it.phonologicalText.effectiveVarnas.isNotEmpty() } ?: continue
        val follower = followingTerm.phonologicalText.effectiveVarnas.first()
        val nasalStop = (follower.varna as? Vyanjana)?.sthana?.contains(Sthana.NASIKA) == true
        if (!nasalStop && !follower.nasalized) continue
        if (inPratyaya && followingTerm.kind != TermKind.PRATYAYA) continue
        return YarNasalTarget(term, replacement)
    }
    return null
}
