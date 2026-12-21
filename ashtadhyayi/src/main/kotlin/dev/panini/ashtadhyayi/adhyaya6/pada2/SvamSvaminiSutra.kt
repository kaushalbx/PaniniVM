package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.17 स्वं स्वामिनि: गोस्वा॑मी, अश्व॑स्वामी; but प॒र॒म॒स्वा॒मी (Kāśikā). The sense is the speaker's to state.
 */
object SvamSvaminiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.17",
    text = "स्वं स्वामिनि",
    hindiExplanation = "स्वामिन् से पहले उसकी संपत्ति का नाम अपना स्वर रखता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620017,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.second == "स्वामिन्" && (SamasaSense.SVA in s.senses)

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.17: the first member keeps its accent (${s.first} + ${s.second}).")
    }
}
