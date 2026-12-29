package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.167 मुखं स्वाङ्गम्: गौ॒र॒मु॒खः; but दी॒र्घमु॑खा शाला (Kāśikā). The sense is the speaker's to state.
 */
object MukhamSvangamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.167",
    text = "मुखं स्वाङ्गम्",
    hindiExplanation = "शरीर का अंग होने पर बहुव्रीहि में मुख अन्त में उदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620167,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.bahuvrihi && s.second == "मुख" && SamasaSense.SVANGA in s.senses &&
            // After these two it is optional (6.2.169).
            SamasaSense.NISHTHANTA_PURVA !in s.senses && SamasaSense.UPAMANA !in s.senses

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.2.167: the compound is accented at its end (${s.first} + ${s.second}).")
    }
}
