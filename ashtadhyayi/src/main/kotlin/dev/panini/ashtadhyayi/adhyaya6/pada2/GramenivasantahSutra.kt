package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.84 ग्रामेऽनिवसन्तः: मल्ल॑ग्रामः, देव॑ग्रामः; but दा॒क्षि॒ग्रा॒मः (Kāśikā). The sense is the speaker's to state.
 */
object GramenivasantahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.84",
    text = "ग्रामेऽनिवसन्तः",
    hindiExplanation = "ग्राम से पहले का पद आदि में उदात्त होता है, जब वह वहाँ के निवासी न बताए।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620084,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.second == "ग्राम" && !(SamasaSense.NIVASANTAH in s.senses)

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(0, sutra), "6.2.84: the first member is accented on its first vowel (${s.first} + ${s.second}).")
    }
}
