package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.57 कतरकतमौ कर्मधारये: क॒त॒रक॑ठः, क॒त॒र॒क॒ठः (Kāśikā).
 */
object KatarakatamauKarmadharayeSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.57",
    text = "कतरकतमौ कर्मधारये",
    hindiExplanation = "कर्मधारय में कतर और कतम विकल्प से अपना स्वर रखते हैं।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 2,
    optional = true,
    kramaValue = 620057,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.karmadharaya && s.first in setOf("कतर", "कतम")

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.57: the first member keeps its accent (${s.first} + ${s.second}).")
    }

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "6.2.57 is optional.", applied = false))
}
