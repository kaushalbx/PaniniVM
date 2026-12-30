package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.ashtadhyayi.adhyaya2.pada4.retaining
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.1.5 उभे अभ्यस्तम्: the two together, the abhyāsa and the root, are abhyasta: ददति, ददतु. */
object UbheAbhyastamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.5", text = "उभे अभ्यस्तम्",
    hindiExplanation = "द्वित्व के दोनों रूप मिलकर अभ्यस्त कहलाते हैं।",
    type = SutraType.SAMJNA, chapter = 6, pada = 1, optional = false, kramaValue = 610005,
    role = SutraRole.Samjna, action = SutraAction.SAMJNA, scope = SutraScope.DERIVATION, priority = SutraPriority.APAVADA,
), DerivationSutra {
    fun names(state: DerivationState): Boolean = state.samjnas.any { it.targetId == "abhyasa" && it.samjna == Samjna.ABHYASA }

    /** the abhyasta rules asks it. */
    override fun matches(context: DerivationState) = false

    override fun apply(context: DerivationState) = DerivationChange(context, "6.1.5 acts through the abhyasta rules.")
}
