package dev.panini.derivation

import dev.panini.shiksha.Samjna

/** Whether [left] and [right] are both members designated सङ्ख्या, as in चतुर् + शत. */
fun DerivationState.areNumeralMembers(left: DerivationTerm, right: DerivationTerm): Boolean =
    listOf(left.id, right.id).all { id -> samjnas.any { it.targetId == id && it.samjna == Samjna.SANKHYA } }
