package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.72 गोबिडालसिंहसैन्धवेषूपमाने: धान्य॑गवः, तृण॑सिंहः; but प॒र॒म॒सिं॒हः (Kāśikā). The sense is the speaker's to state.
 */
object GobidalasimhaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.72",
    text = "गोबिडालसिंहसैन्धवेषूपमाने",
    hindiExplanation = "उपमा में गो, बिडाल, सिंह और सैन्धव से पहले का पद आदि में उदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620072,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && (SamasaSense.UPAMANA in s.senses) && s.second in setOf("गो", "गव", "बिडाल", "सिंह", "सैन्धव")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(0, sutra), "6.2.72: the first member is accented on its first vowel (${s.first} + ${s.second}).")
    }
}
