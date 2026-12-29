package dev.panini.ashtadhyayi.adhyaya1.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 1.1.25: a number word made with डति (5.2.41) is षट् too, so जस् and शस् drop by 7.1.22: कति.
 */
object DatiCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "1.1.25",
    text = "डति च",
    hindiExplanation = "डति-प्रत्ययान्त संख्या की षट् संज्ञा होती है: कति।",
    type = SutraType.SAMJNA,
    chapter = 1,
    pada = 1,
    optional = false,
    kramaValue = 110025,
    role = SutraRole.Samjna,
    action = SutraAction.SAMJNA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    // डति is only after किम्, यद् and तद् (5.2.41 and the Kāśikā there).
    private fun target(context: DerivationState) = context.terms.firstOrNull { it.kind == TermKind.PRATIPADIKA && it.upadesha in setOf("कति", "यति", "तति") &&
        context.samjnas.none { s -> s.targetId == it.id && s.samjna == Samjna.SHAT } }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val stem = requireNotNull(target(context))
        return DerivationChange(context.withSamjnas(setOf(SamjnaAssignment(stem.id, Samjna.SHAT))), "1.1.25 names ${stem.surface}, made with डति, षट्.")
    }
}
