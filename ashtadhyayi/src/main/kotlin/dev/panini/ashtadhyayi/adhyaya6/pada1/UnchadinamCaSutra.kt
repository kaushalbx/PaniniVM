package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.1.160 उञ्छादीनां च: उञ्छ and the like are accented at their end, among them युग of an age or a yoke, गर as poison, and वेग, वेद, वेष्ट and बन्ध as means: उ॒ञ्छः, म्ले॒च्छः, ज॒पः. */
object UnchadinamCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.160", text = "उञ्छादीनां च",
    hindiExplanation = "उञ्छ आदि अन्तोदात्त होते हैं।",
    type = SutraType.APAVADA, chapter = 6, pada = 1, optional = false, kramaValue = 610160,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(step: SvaraStep): Boolean = step.shabda?.let { dev.panini.ganapatha.GanaPatha.contains(209, it.word) || it.word == "युग" && it.says(ShabdaSense.KALA_RATHANGA) || it.word == "गर" && it.says(ShabdaSense.DUSHYA) || it.word in setOf("वेग", "वेद", "वेष्ट", "बन्ध") && it.says(ShabdaSense.KARANA) } == true

    override fun matches(context: DerivationState) = context.context.svaraStep?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.1.160 accents the word with ${step.name}.")
    }
}
