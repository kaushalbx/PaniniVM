package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna

/** The places where one term meets the next that an external sandhi rule may act on: the last two terms, and any two finished words of a sentence. */
internal fun DerivationState.wordBoundaries(): List<Int> = (0 until terms.lastIndex).filter { index ->
    index == terms.lastIndex - 1 || terms[index].completedPadaOrigins.isNotEmpty() && terms[index + 1].completedPadaOrigins.isNotEmpty()
}

/** Three or more finished words joined in one derivation. */
internal val DerivationState.isSentence: Boolean get() = terms.size > 2 && terms.all { it.completedPadaOrigins.isNotEmpty() }

/** In a sentence, the first two neighbouring words whose meeting vowels [admits] and where nothing has kept [sutra] away; null when the terms are no sentence. */
internal fun DerivationState.sentencePair(sutra: String, admits: (Varna, Varna) -> Boolean): Pair<Int, Int>? = if (!isSentence) null else
    (0 until terms.lastIndex).firstOrNull { index ->
        val last = terms[index].varnas.lastOrNull()
        val first = terms[index + 1].varnas.firstOrNull()
        last is Svara && first is Svara && admits(last, first) && !isBlockedAtBoundary(sutra, terms[index].id, terms[index + 1].id)
    }?.let { it to it + 1 }

/** One boundary settled finishes two words, but not a sentence: its other boundaries still have their turn. */
internal fun DerivationState.boundarySettled(): DerivationState = if (isSentence) this else copy(stage = DerivationStage.FINAL)

/** The उ of 6.1.113 or 6.1.114 still waits for its guṇa (6.1.87), so the next word's रुँ has not its turn yet. */
internal fun DerivationState.utvaAwaitsGuna(): Boolean = substitutions.lastOrNull()?.takeIf { it.sutra == "6.1.113" || it.sutra == "6.1.114" }?.let { made ->
    terms.any { it.id == made.targetId && it.completedPadaOrigins.isNotEmpty() && it.varnas.takeLast(2) == listOf(Svara.A, Svara.U) }
} ?: false
