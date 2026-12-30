package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.79 णिनि: पुष्प॑हारी, फल॑हारी (Kāśikā). The sense is the speaker's to state.
 */
object NiniSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.79",
    text = "णिनि",
    hindiExplanation = "णिनि प्रत्यय वाले उत्तरपद से पहले का पद आदि में उदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620079,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && SamasaSense.NINI in s.senses && SamasaSense.UPAMANA !in s.senses // 6.2.80

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(0, sutra), "6.2.79: the first member is accented on its first vowel (${s.first} + ${s.second}).")
    }
}
