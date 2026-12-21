package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.127 चीरमुपमानम्: व॒स्त्र॒चीर॑म्; but प॒र॒म॒ची॒रम् (Kāśikā). The sense is the speaker's to state.
 */
object CiramUpamanamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.127",
    text = "चीरमुपमानम्",
    hindiExplanation = "उपमा में चीर आदि में उदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620127,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.second == "चीर" && (SamasaSense.UPAMANA in s.senses)

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(s.uttaradi, sutra), "6.2.127: the second member is accented on its first vowel (${s.first} + ${s.second}).")
    }
}
