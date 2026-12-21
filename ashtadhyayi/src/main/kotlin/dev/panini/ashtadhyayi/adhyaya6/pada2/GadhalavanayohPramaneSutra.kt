package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.4 गाधलवणयोः प्रमाणे: शम्ब॑गाधम्, गोल॑वणम् (Kāśikā). The sense is the speaker's to state.
 */
object GadhalavanayohPramaneSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.4",
    text = "गाधलवणयोः प्रमाणे",
    hindiExplanation = "माप बताने वाले तत्पुरुष में गाध और लवण से पहले का पद अपना स्वर रखता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620004,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && (SamasaSense.PRAMANA in s.senses) && s.second in setOf("गाध", "लवण")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.4: the first member keeps its accent (${s.first} + ${s.second}).")
    }
}
