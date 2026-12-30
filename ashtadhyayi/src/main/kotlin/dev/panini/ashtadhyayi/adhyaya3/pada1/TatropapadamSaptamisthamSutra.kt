package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 3.1.92 तत्रोपपदं सप्तमीस्थम्: a word that a sūtra of this section names in the seventh case (कर्मणि, स्तम्बकर्णयोः) is the उपपद. The speaker states it, and
 * its relation to the root, in [KrtWords].
 */
object TatropapadamSaptamisthamSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.92", text = "तत्रोपपदं सप्तमीस्थम्",
    hindiExplanation = "धातु के अधिकार में सप्तमी से निर्दिष्ट पद की उपपद संज्ञा होती है।",
    type = SutraType.SAMJNA, chapter = 3, pada = 1, optional = false, kramaValue = 310092,
    role = SutraRole.Samjna, action = SutraAction.SAMJNA, scope = SutraScope.DERIVATION,
), DerivationSutra {
    private fun word(context: DerivationState) = context.terms.firstOrNull { it.id == "upapada" }

    override fun matches(context: DerivationState) = word(context)?.let { SamjnaAssignment(it.id, Samjna.UPAPADA) !in context.samjnas } == true

    override fun apply(context: DerivationState): DerivationChange {
        val word = requireNotNull(word(context))
        return DerivationChange(context.copy(samjnas = context.samjnas + SamjnaAssignment(word.id, Samjna.UPAPADA)), "3.1.92 calls ${word.surface} an upapada.")
    }
}
