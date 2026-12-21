package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.13 गन्तव्यपण्यं वाणिजे: म॒द्रवा॑णिजः, अश्व॑वाणिजः; but प॒र॒म॒वा॒णि॒जः (Kāśikā). The sense is the speaker's to state.
 */
object GantavyapanyamVanijeSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.13",
    text = "गन्तव्यपण्यं वाणिजे",
    hindiExplanation = "वाणिज से पहले, जहाँ जाना है या जो बेचना है उसका नाम अपना स्वर रखता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620013,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.second == "वाणिज" && (SamasaSense.GANTAVYA_PANYA in s.senses)

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.13: the first member keeps its accent (${s.first} + ${s.second}).")
    }
}
