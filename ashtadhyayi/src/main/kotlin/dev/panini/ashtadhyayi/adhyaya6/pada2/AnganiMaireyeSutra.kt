package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.70 अङ्गानि मैरेये: गुड॑मैरेयः, मधु॑मैरेयः; but प॒र॒म॒मै॒रे॒यः (Kāśikā). The sense is the speaker's to state.
 */
object AnganiMaireyeSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.70",
    text = "अङ्गानि मैरेये",
    hindiExplanation = "मैरेय से पहले, जिससे वह बनता है उसके नाम का आदि उदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620070,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.second == "मैरेय" && (SamasaSense.ANGA in s.senses)

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(0, sutra), "6.2.70: the first member is accented on its first vowel (${s.first} + ${s.second}).")
    }
}
