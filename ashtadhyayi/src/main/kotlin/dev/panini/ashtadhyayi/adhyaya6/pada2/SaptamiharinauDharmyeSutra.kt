package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.65 सप्तमीहारिणौ धर्म्येऽहरणे: याज्ञि॑काश्वः, the horse due to the sacrificer (Kāśikā).
 */
object SaptamiharinauDharmyeSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.65",
    text = "सप्तमीहारिणौ धर्म्येऽहरणे",
    hindiExplanation = "आचार से नियत देय बताने वाले पद से पहले सप्तम्यन्त और लेने वाले का नाम आद्युदात्त होता है।",
    type = SutraType.APAVADA,
    chapter = 6,
    pada = 2,
    optional = false,
    kramaValue = 620065,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.tatpurusha && SamasaSense.DHARMYA in s.senses && s.second != "हरण" && (s.purvapada == "SAPTAMI" || SamasaSense.HARIN in s.senses)

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.start, sutra), "6.2.65: the first member is accented on its first vowel (${s.first} + ${s.second}).")
    }
}
