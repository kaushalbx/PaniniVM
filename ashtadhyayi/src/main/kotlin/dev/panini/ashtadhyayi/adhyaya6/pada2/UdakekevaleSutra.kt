package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.96 उदकेऽकेवले: गु॒डोद॑कम्, ति॒लोद॑कम्; but शी॒तो॒द॒कम् (Kāśikā). The sense is the speaker's to state.
 */
object UdakekevaleSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.96",
    text = "उदकेऽकेवले",
    hindiExplanation = "मिले हुए जल के अर्थ में उदक से पहले के पद का अन्त उदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620096,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.second == "उदक" && (SamasaSense.MISHRA in s.senses)

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(s.purvanta, sutra), "6.2.96: the first member is accented on its last vowel (${s.first} + ${s.second}).")
    }
}
