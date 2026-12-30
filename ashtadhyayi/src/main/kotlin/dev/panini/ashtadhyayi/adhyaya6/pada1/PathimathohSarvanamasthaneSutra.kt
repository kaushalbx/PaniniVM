package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.1.199 पथिमथोः सर्वनामस्थाने: पथिन् and मथिन् are accented on their first vowel before the strong endings: पन्थाः॑, पन्था॑नौ. */
object PathimathohSarvanamasthaneSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.199", text = "पथिमथोः सर्वनामस्थाने",
    hindiExplanation = "सर्वनामस्थान परे पथिन् और मथिन् आद्युदात्त होते हैं।",
    type = SutraType.APAVADA, chapter = 6, pada = 1, optional = false, kramaValue = 610199,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(step: SvaraStep): Boolean = step.sup?.let { it.stem in setOf("पथिन्", "मथिन्") && it.sarvanamasthana } == true

    override fun matches(context: DerivationState) = context.context.svaraStep?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.start, sutra), "6.1.199 accents the word with ${step.name}.")
    }
}
