package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.ItProcessingPhase
import dev.panini.derivation.TermKind
import dev.panini.derivation.isPadaFinalVarna
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Vyanjana

internal fun dhutTarget(state: DerivationState, final: Vyanjana, sutra: String): DerivationTerm? {
    for (index in 0 until state.terms.lastIndex) {
        val left = state.terms[index]
        val right = state.terms[index + 1]
        if (left.varnas.lastOrNull() != final || !state.isPadaFinalVarna(left, left.varnas.lastIndex)) continue
        if (right.varnas.firstOrNull() != Vyanjana.SA || sutra in right.establishedBySutras) continue
        if (state.samjnas.none { it.targetId == right.id && it.samjna == Samjna.PADA }) continue
        return right
    }
    return null
}

internal fun introduceDhut(context: DerivationState, right: DerivationTerm, sutra: String): DerivationChange {
    val upadesha = "धुँट्"
    val augment = DerivationTerm("${right.id}-dhut", upadesha, TermKind.AGAMA,
        upadesha = upadesha, createdBySutra = sutra,
        itProcessingPhase = ItProcessingPhase.RAW_UPADESHA, augmentTargetId = right.id)
    return DerivationChange(context.addTerm(augment),
        "$sutra optionally introduces raw dhut as the initial member of the following s-leading pada.")
}
