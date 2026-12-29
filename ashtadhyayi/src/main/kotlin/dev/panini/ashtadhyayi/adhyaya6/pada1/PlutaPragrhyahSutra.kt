package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.DerivationTerm
import dev.panini.shiksha.Samjna
import dev.panini.shiksha.Svara
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 6.1.125: pluta-pragṛhyā aci nityam.
 * Pluta and pragṛhya vowels remain as they are (prakṛtibhāva) when followed by a vowel.
 * This rule blocks general sandhi rules like 6.1.77 (Iko yaṇ aci).
 */
object PlutaPragrhyahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.125",
    text = "प्लुतप्रगृह्या अचि नित्यम्",
    hindiExplanation = "प्लुत और प्रगृह्य स्वर के बाद अच् (कोई स्वर) होने पर प्रकृतिभाव होता है (सन्धि नहीं होती)।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610125,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.VARNA,
    stage = dev.panini.sutra.SutraStage.SANDHI,
    blocks = setOf("6.1.77", "6.1.78", "6.1.87", "6.1.88", "6.1.101", "6.1.109")
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        if (context.stage == DerivationStage.FINAL) return false
        return boundary(context) != null
    }

    private fun boundary(context: DerivationState): Int? = context.wordBoundaries().firstOrNull { index ->
        // In a sentence a boundary already kept apart is done, and the next may have its turn.
        eligible(context, context.terms[index], context.terms[index + 1]) &&
            !(context.isSentence && context.isBlockedAtBoundary("6.1.101", context.terms[index].id, context.terms[index + 1].id))
    }

    private fun eligible(context: DerivationState, left: DerivationTerm, right: DerivationTerm): Boolean {

        // 1. Check if left term is designated as Pragṛhya
        val isPragrhya = context.samjnas.any { it.targetId == left.id && it.samjna == Samjna.PRAGRHYA }
        val isPluta = context.samjnas.any { it.targetId == left.id && it.samjna == Samjna.Phono.PLUTA }
        if (!isPragrhya && !isPluta) return false
        // 6.1.129: a pluta that is not pragṛhya, before the upasthita इति, is as if not pluta; ई३ is left to 6.1.130.
        if (!isPragrhya && right.surface == "इति" && left.varnas.lastOrNull() != Svara.II) return false

        // 2. Check if right term starts with a vowel (Ac)
        return right.varnas.firstOrNull() is Svara
    }

    override fun apply(context: DerivationState): DerivationChange {
        val index = requireNotNull(boundary(context))
        val left = context.terms[index]
        val right = context.terms[index + 1]
        var protected = context
        for (rule in blocks) protected = protected.blockAtBoundary(rule, left.id, right.id, sutra)
        // Prakṛtibhāva means the state remains unchanged, but we move the stage forward
        // to indicate that sandhi has been "processed" (or rather, bypassed).
        return DerivationChange(
            state = protected.boundarySettled(),
            explanation = "6.1.125: Pragṛhya status prevents sandhi (prakṛtibhāva)."
        )
    }
}
