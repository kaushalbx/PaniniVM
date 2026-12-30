package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.1.216 त्यागरागहासकुहश्वठक्रथानाम्: so may त्याग, राग, हास, कुह, श्वठ and क्रथ: त्यागः॑, त्या॒गः. */
object TyagaragahasaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.216", text = "त्यागरागहासकुहश्वठक्रथानाम्",
    hindiExplanation = "त्याग, राग, हास, कुह, श्वठ और क्रथ विकल्प से आद्युदात्त होते हैं।",
    type = SutraType.VIBHASHA, chapter = 6, pada = 1, optional = true, kramaValue = 610216,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(step: SvaraStep): Boolean = step.shabda?.let { it.word in setOf("त्याग", "राग", "हास", "कुह", "श्वठ", "क्रथ") } == true

    override fun matches(context: DerivationState) = context.context.svaraStep?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.start, sutra), "6.1.216 accents the word with ${step.name}.")
    }

    override val hasAlternatives = true

    /** Else the word keeps its own accent. */
    override fun applyAll(state: DerivationState): List<DerivationChange> = listOf(apply(state), DerivationChange(state, "6.1.216 is optional: the word keeps its accent."))
}
