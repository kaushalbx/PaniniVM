package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.1.212 ङयि च: and before ङे: तुभ्य॑म्, मह्य॑म्. */
object NgayiCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.212", text = "ङयि च",
    hindiExplanation = "ङे परे भी युष्मद् और अस्मद् आद्युदात्त होते हैं।",
    type = SutraType.APAVADA, chapter = 6, pada = 1, optional = false, kramaValue = 610212,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(step: SvaraStep): Boolean = step.sup?.let { it.stem in setOf("युष्मद्", "अस्मद्") && it.vibhakti == Vibhakti.CHATURTHI && it.vacana == Vacana.EKAVACANA } == true

    override fun matches(context: DerivationState) = context.context.svaraStep?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.start, sutra), "6.1.212 accents the word with ${step.name}.")
    }
}
