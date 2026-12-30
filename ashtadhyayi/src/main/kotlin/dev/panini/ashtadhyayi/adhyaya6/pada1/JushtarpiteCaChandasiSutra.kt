package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.1.209 जुष्टार्पिते च छन्दसि: so may जुष्ट and अर्पित in the Veda: जुष्टः॑, जु॒ष्टः. */
object JushtarpiteCaChandasiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.209", text = "जुष्टार्पिते च छन्दसि",
    hindiExplanation = "वेद में जुष्ट और अर्पित विकल्प से आद्युदात्त होते हैं।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 1, optional = true, kramaValue = 610209,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(step: SvaraStep): Boolean = step.shabda?.let { it.word in setOf("जुष्ट", "अर्पित") && it.says(ShabdaSense.CHANDAS) } == true

    override fun matches(context: DerivationState) = context.context.svaraStep?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.start, sutra), "6.1.209 accents the word with ${step.name}.")
    }

    override val hasAlternatives = true

    /** Else the word keeps its own accent. */
    override fun applyAll(state: DerivationState): List<DerivationChange> = listOf(apply(state), DerivationChange(state, "6.1.209 is optional: the word keeps its accent."))
}
