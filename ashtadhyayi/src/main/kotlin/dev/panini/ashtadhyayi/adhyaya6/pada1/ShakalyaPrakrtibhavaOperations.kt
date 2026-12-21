package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationTerm
import dev.panini.derivation.isPadaFinalVarna
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.shiksha.toHrasva

/** The vowel sandhis a prakṛtibhāva leaves unapplied, as 6.1.125 blocks them. */
internal val vowelSandhis = setOf("6.1.77", "6.1.78", "6.1.87", "6.1.88", "6.1.101", "6.1.109")

/** A pada-final vowel and the vowel opening the next pada, unless the left is already pragṛhya. */
internal fun DerivationState.vowelBoundary(): Triple<DerivationTerm, Svara, Svara>? {
    if (stage == DerivationStage.FINAL || terms.size < 2) return null
    val left = terms[terms.size - 2]
    val right = terms.last()
    // Inside a verb the vikaraṇa before its tiṅ ending is no pada: सुन्वन्ति, कुर्वते.
    if (right.sourceTingAffix != null) return null
    val last = left.varnas.lastOrNull() as? Svara ?: return null
    val first = right.varnas.firstOrNull() as? Svara ?: return null
    if (!isPadaFinalVarna(left, left.varnas.lastIndex)) return null
    if (samjnas.any { it.targetId == left.id && it.samjna == Samjna.PRAGRHYA }) return null
    return Triple(left, last, first)
}

/** Keeps both vowels with the left one shortened (हरस्वश्च) and blocks the vowel sandhis. */
internal fun DerivationState.shortenAndKeep(left: DerivationTerm, sutra: String): DerivationState {
    val last = left.varnas.last() as Svara
    var state = if (last.toHrasva() == last) this
        else replaceTermVarna(left.id, left.varnas.lastIndex, listOf(last.toHrasva()), sutra)
    val right = state.terms.last()
    for (rule in vowelSandhis) state = state.blockAtBoundary(rule, left.id, right.id, sutra)
    return state.copy(stage = DerivationStage.FINAL)
}
