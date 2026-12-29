package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.39 क्षुल्लकश्च वैश्वदेवे: क्षु॒ल्ल॒कवै॑श्वदेवम्, म॒हावै॑श्वदेवम् (Kāśikā).
 */
object KshullakashCaVaishvadeveSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.39",
    text = "क्षुल्लकश्च वैश्वदेवे",
    hindiExplanation = "वैश्वदेव से पहले क्षुल्लक और महत् अपना स्वर रखते हैं।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620039,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && s.first in setOf("क्षुल्लक", "महत्", "महा") && s.second == "वैश्वदेव"

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.before, sutra), "6.2.39: the first member keeps its accent (${s.first} + ${s.second}).")
    }
}
