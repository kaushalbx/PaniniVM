package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.1.221 ईवत्याः: and so is one in ईवती: अ॒ही॒व॒ती. */
object IvatyahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.221", text = "ईवत्याः",
    hindiExplanation = "संज्ञा में ईवती वाला शब्द अन्तोदात्त होता है।",
    type = SutraType.APAVADA, chapter = 6, pada = 1, optional = false, kramaValue = 610221,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(step: SvaraStep): Boolean = step.shabda?.let { it.says(ShabdaSense.SAMJNA) && it.affix == "मतुप्" && it.word.toVarnas().takeLast(5) == listOf(Svara.II, Vyanjana.VA, Svara.A, Vyanjana.TA, Svara.II) } == true

    override fun matches(context: DerivationState) = context.context.svaraStep?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.1.221 accents the word with ${step.name}.")
    }
}
