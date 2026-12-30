package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.1.214 ईडवन्दवृशंसदुहां ण्यतः: the words in ण्यत् of ईड्, वन्द्, वृ, शंस् and दुह् are accented on their first vowel: ईड्यः॑, वन्द्यः॑, वार्यः॑, शंस्यः॑, दोह्या॑. */
object IdavandavrshamsaduhamNyatahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.214", text = "ईडवन्दवृशंसदुहां ण्यतः",
    hindiExplanation = "ईड्, वन्द्, वृ, शंस् और दुह् के ण्यत् वाले शब्द आद्युदात्त होते हैं।",
    type = SutraType.APAVADA, chapter = 6, pada = 1, optional = false, kramaValue = 610214,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(step: SvaraStep): Boolean = step.shabda?.let { it.word in setOf("ईड्य", "वन्द्य", "वार्य", "शंस्य", "दोह्य", "दोह्या") && it.affix in setOf(null, "ण्यत्") } == true

    override fun matches(context: DerivationState) = context.context.svaraStep?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.start, sutra), "6.1.214 accents the word with ${step.name}.")
    }
}
