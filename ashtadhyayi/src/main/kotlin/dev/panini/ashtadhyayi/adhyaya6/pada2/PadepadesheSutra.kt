package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.7 पदेऽपदेशे: मूत्र॑पदेन प्रस्थितः; but वि॒ष्णु॒पदम् (Kāśikā). The sense is the speaker's to state.
 */
object PadepadesheSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.7",
    text = "पदेऽपदेशे",
    hindiExplanation = "बहाने के अर्थ में पद से पहले का पद अपना स्वर रखता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620007,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.second == "पद" && (SamasaSense.APADESHA in s.senses)

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.7: the first member keeps its accent (${s.first} + ${s.second}).")
    }
}
