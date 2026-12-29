package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.9 शारदेऽनार्तवे: रज्जु॑शारदमुदकम्, water just drawn (Kāśikā).
 */
object SharadeNartaveSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.9",
    text = "शारदेऽनार्तवे",
    hindiExplanation = "ताज़ा अर्थ वाले (ऋतुवाची नहीं) शारद से पहले का पद अपना स्वर रखता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620009,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.second == "शारद" && SamasaSense.ANARTAVA in s.senses

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.9: the first member keeps its accent (${s.first} + ${s.second}).")
    }
}
