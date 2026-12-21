package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.30 बह्वन्यतरस्याम्: ब॒हुक॑पालः, ब॒हु॒क॒पा॒लः (Kāśikā). The sense is the speaker's to state.
 */
object BahvanyatarasyamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.30",
    text = "बह्वन्यतरस्याम्",
    hindiExplanation = "वहाँ बहु विकल्प से अपना स्वर रखता है।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 2,
    optional = true,
    kramaValue = 620030,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.dvigu && s.first == "बहु" && (s.second in setOf("कपाल", "भगाल", "शराव") || (SamasaSense.KALA in s.senses) || s.secondEndsInIk)

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.30: the first member keeps its accent (${s.first} + ${s.second}).")
    }

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "6.2.30 is optional.", applied = false))
}
