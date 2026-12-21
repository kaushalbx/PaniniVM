package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.107 उदराश्वेषुषु: वृ॒कोद॑रः, दा॒मोद॑रः, म॒हेषुः॑ (Kāśikā). The sense is the speaker's to state.
 */
object UdarashveshushuSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.107",
    text = "उदराश्वेषुषु",
    hindiExplanation = "नाम होने पर बहुव्रीहि में उदर, अश्व और इषु से पहले के पद का अन्त उदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620107,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.bahuvrihi && (SamasaSense.SAMJNA in s.senses) && s.second in setOf("उदर", "अश्व", "इषु")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(s.purvanta, sutra), "6.2.107: the first member is accented on its last vowel (${s.first} + ${s.second}).")
    }
}
