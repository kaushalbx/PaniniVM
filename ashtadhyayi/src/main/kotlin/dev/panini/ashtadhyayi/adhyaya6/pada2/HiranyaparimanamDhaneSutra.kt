package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.55 हिरण्यपरिमाणं धने: द्वि॒सु॒व॒र्णध॑नम्, द्वि॒सु॒व॒र्ण॒ध॒नम् (Kāśikā). The sense is the speaker's to state.
 */
object HiranyaparimanamDhaneSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.55",
    text = "हिरण्यपरिमाणं धने",
    hindiExplanation = "धन से पहले सोने का माप विकल्प से अपना स्वर रखता है।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 2,
    optional = true,
    kramaValue = 620055,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.second == "धन" && (SamasaSense.HIRANYA_PARIMANA in s.senses)

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.55: the first member keeps its accent (${s.first} + ${s.second}).")
    }

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "6.2.55 is optional.", applied = false))
}
