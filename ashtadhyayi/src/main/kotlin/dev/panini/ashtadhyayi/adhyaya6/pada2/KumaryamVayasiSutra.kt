package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.95 कुमार्यां वयसि: वृ॒द्धकु॑मारी, ज॒रत्कु॑मारी; but प॒र॒म॒कु॒मा॒री (Kāśikā). The sense is the speaker's to state.
 */
object KumaryamVayasiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.95",
    text = "कुमार्यां वयसि",
    hindiExplanation = "आयु बताने पर कुमारी से पहले के पद का अन्त उदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620095,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.second == "कुमारी" && (SamasaSense.VAYAS in s.senses)

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(s.purvanta, sutra), "6.2.95: the first member is accented on its last vowel (${s.first} + ${s.second}).")
    }
}
