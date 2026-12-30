package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.1.219 मतोः पूर्वमात्संज्ञायां स्त्रियाम्: in a feminine name the आ before मतुप् is udātta: उ॒दु॒म्ब॒राव॑ती. */
object MatohPurvamAtSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.219", text = "मतोः पूर्वमात्संज्ञायां स्त्रियाम्",
    hindiExplanation = "स्त्रीलिङ्ग संज्ञा में मतुप् से पूर्व आ उदात्त होता है।",
    type = SutraType.APAVADA, chapter = 6, pada = 1, optional = false, kramaValue = 610219,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(step: SvaraStep): Boolean = step.shabda?.let { it.says(ShabdaSense.SAMJNA) && it.affix == "मतुप्" && it.word.toVarnas().takeLast(5) == listOf(Svara.AA, Vyanjana.VA, Svara.A, Vyanjana.TA, Svara.II) } == true

    override fun matches(context: DerivationState) = context.context.svaraStep?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.last - 2, sutra), "6.1.219 accents the word with ${step.name}.")
    }
}
