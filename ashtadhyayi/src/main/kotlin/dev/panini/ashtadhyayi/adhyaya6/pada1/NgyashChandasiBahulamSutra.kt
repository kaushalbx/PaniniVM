package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.1.178 ङ्याश्छन्दसि बहुलम्: in the Veda नाम् after a feminine in ङी is udātta, freely: ब॒ह्वी॒नाम्, न॒दीना॑म्. */
object NgyashChandasiBahulamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.178", text = "ङ्याश्छन्दसि बहुलम्",
    hindiExplanation = "वेद में ङ्यन्त से परे नाम् बहुल करके उदात्त होता है।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 1, optional = true, kramaValue = 610178,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(step: SvaraStep): Boolean = step.sup?.let { it.chandas && it.vibhakti == Vibhakti.SASTHI && it.vacana == Vacana.BAHUVACANA && it.firstSound in setOf(Vyanjana.NA, Vyanjana.NNA) && it.suffixes.any { suffix -> suffix in setOf("ङीप्", "ङीष्", "ङीन्") } } == true

    override fun matches(context: DerivationState) = context.context.svaraStep?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.first, sutra), "6.1.178 accents the word with ${step.name}.")
    }

    override val hasAlternatives = true

    override fun applyAll(state: DerivationState): List<DerivationChange> = listOf(apply(state), DerivationChange(state, "6.1.178 is optional.", applied = false))
}
