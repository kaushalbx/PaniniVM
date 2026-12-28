package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.*
import dev.panini.shiksha.*

/*
 * 6.1.115–6.1.121: a pada-final ए or ओ and the अ after it stay as they are (प्रकृत्या), so neither 6.1.109 nor 6.1.78 acts.
 * Each sūtra asks what the speaker states: that both words stand within a quarter of a ṛk, or that the text is a yajus.
 */

internal val engSandhis = setOf("6.1.78", "6.1.109")

/** The first pada-final एङ् with अ after it that [allowed] accepts and nothing yet protects. */
internal fun DerivationState.engBeforeAt(allowed: (DerivationTerm, DerivationTerm) -> Boolean): Pair<DerivationTerm, DerivationTerm>? =
    terms.zipWithNext().firstOrNull { (left, right) ->
        left.varnas.lastOrNull() in setOf(Svara.E, Svara.O) && right.varnas.firstOrNull() == Svara.A &&
            isPadaFinalVarna(left, left.varnas.lastIndex) && !isBlockedAtBoundary("6.1.109", left.id, right.id) && allowed(left, right)
    }

internal fun DerivationState.keepBoundary(pair: Pair<DerivationTerm, DerivationTerm>, rules: Set<String>, sutra: String) =
    rules.fold(this) { state, rule -> state.blockAtBoundary(rule, pair.first.id, pair.second.id, sutra) }

internal fun DerivationState.isYajus() = context.has(DerivationalEnvironment.YAJUSH)

/** The first vowel of the word is anudātta, as the speaker states its accent. */
internal fun DerivationTerm.beginsAnudatta() = grammaticalAccents.any { it.varnaIndex == 0 && it.accent == AccentType.ANUDATTA }
