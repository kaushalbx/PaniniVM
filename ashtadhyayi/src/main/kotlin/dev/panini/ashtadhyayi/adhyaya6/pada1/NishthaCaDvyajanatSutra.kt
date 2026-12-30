package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.1.205 निष्ठा च द्व्यजनात्: a name of two vowels in the niṣṭhā, whose first is not आ, is accented on its first vowel: दत्तः॑, गुप्तः॑, बुद्धः॑. */
object NishthaCaDvyajanatSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.205", text = "निष्ठा च द्व्यजनात्",
    hindiExplanation = "संज्ञा में दो अच् वाला निष्ठान्त, जिसका आदि आ न हो, आद्युदात्त होता है।",
    type = SutraType.APAVADA, chapter = 6, pada = 1, optional = false, kramaValue = 610205,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(step: SvaraStep): Boolean = step.shabda?.let { it.says(ShabdaSense.SAMJNA) && it.affix in setOf("क्त", "क्तवतुँ") && it.vowels == 2 && it.word.toVarnas().first { sound -> sound is Svara } != Svara.AA } == true

    override fun matches(context: DerivationState) = context.context.svaraStep?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.start, sutra), "6.1.205 accents the word with ${step.name}.")
    }
}
