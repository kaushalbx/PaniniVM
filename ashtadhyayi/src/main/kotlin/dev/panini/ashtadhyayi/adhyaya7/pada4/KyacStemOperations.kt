package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.derivation.*
import dev.panini.shiksha.*

/** The noun before a क्यच् that has lost its markers. */
internal fun kyacStem(context: DerivationState, stems: Set<String>): DerivationTerm? = context.terms.zipWithNext().firstOrNull { (stem, affix) ->
    affix.upadesha == "क्यच्" && !affix.itProcessingPending && affix.varnas.firstOrNull() == Vyanjana.YA && stem.upadesha in stems }?.first

/** The upasarga nearest the root, whether the speaker joins it to a verb or it stands before a kṛt word. */
internal fun nearestUpasarga(context: DerivationState): String? = context.effectiveContext.upasargas.lastOrNull()
    ?: context.effectiveContext.krtWords?.upasargas?.lastOrNull()
    ?: context.terms.takeWhile { it.kind != TermKind.DHATU }.lastOrNull { term -> context.samjnas.any { it.targetId == term.id && it.samjna == Samjna.UPASARGA } }?.upadesha
