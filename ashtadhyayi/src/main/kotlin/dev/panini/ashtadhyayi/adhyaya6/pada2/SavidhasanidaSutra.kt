package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.23 सविधसनीडसमर्यादसवेशसदेशेषु सामीप्ये: म॒द्रस॑विधम्, गान्धा॑रिसनीडम् (Kāśikā). The sense is the speaker's to state.
 */
object SavidhasanidaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.23",
    text = "सविधसनीडसमर्यादसवेशसदेशेषु सामीप्ये",
    hindiExplanation = "पास होने के अर्थ में सविध आदि से पहले का पद अपना स्वर रखता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620023,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && (SamasaSense.SAMIPYA in s.senses) && s.second in setOf("सविध", "सनीड", "समर्याद", "सवेश", "सदेश")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.23: the first member keeps its accent (${s.first} + ${s.second}).")
    }
}
