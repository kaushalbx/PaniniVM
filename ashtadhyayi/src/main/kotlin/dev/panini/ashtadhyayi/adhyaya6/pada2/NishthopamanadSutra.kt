package dev.panini.ashtadhyayi.adhyaya6.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.2.169 निष्ठोपमानादन्यतरस्याम्: प्र॒क्षा॒लि॒त॒मु॒खः, प्र॒क्षा॒लि॒तमु॑खः, प्रक्षा॑लितमुखः; सिं॒ह॒मु॒खः, सिं॒हमु॑खः (Kāśikā).
 */
object NishthopamanadSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.2.169",
    text = "निष्ठोपमानादन्यतरस्याम्",
    hindiExplanation = "निष्ठान्त और उपमानवाची से परे स्वाङ्ग मुख विकल्प से अन्तोदात्त होता है।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 2,
    optional = true,
    kramaValue = 620169,
    role = SutraRole.Vidhi,
    action = SutraAction.VIDHI,
    scope = SutraScope.DERIVATION,
    stage = SutraStage.SVARA,
), DerivationSutra {
    private fun governs(s: SamasaSvara): Boolean =
        s.bahuvrihi && s.second == "मुख" && SamasaSense.SVANGA in s.senses && (SamasaSense.NISHTHANTA_PURVA in s.senses || SamasaSense.UPAMANA in s.senses)

    override fun matches(context: DerivationState) = context.context.svaraStep?.samasa?.let(::governs) == true

    override fun apply(context: DerivationState): DerivationChange {
        val step = requireNotNull(context.context.svaraStep)
        val s = requireNotNull(step.samasa)
        return DerivationChange(context.placeSvara(step.last, sutra), "6.2.169: the compound is accented at its end (${s.first} + ${s.second}).")
    }

    override val hasAlternatives = true

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "6.2.169 is optional.", applied = false))
}
