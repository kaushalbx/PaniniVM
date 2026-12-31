package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 8.2.97 विचार्यमाणानाम्: in weighing alternatives: होतव्यं दीक्षितस्य गृहा३इ (8.2.107 splits the ए). Where
 * the alternatives are set out with नु, in the Veda each is pluta; in ordinary speech 8.2.98 restricts it.
 */
object VicaryamananamSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.97",
    text = "विचार्यमाणानाम्",
    hindiExplanation = "विचार किए जाते वाक्यों की टि को प्लुत होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820097,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.VARNA,
    stage = SutraStage.VOWEL_SANDHI,
    blocks = vowelSandhiBeforePluta,
), DerivationSutra, PlutaSutra {
    private val situations = setOf(DerivationalEnvironment.VICARYAMANA)

    private fun target(state: DerivationState): DerivationTerm? {
        val alternatives = nuAlternatives(state)
        return when {
            alternatives.size < 2 -> sentenceFinalPluta(state, situations)
            state.env(DerivationalEnvironment.CHANDAS) -> alternatives.firstOrNull { unmarked(state, it) }
            else -> null
        }
    }

    override fun matches(context: DerivationState) = situations.any { context.env(it) } && target(context) != null

    override fun apply(context: DerivationState) = markPluta(context, requireNotNull(target(context)), "in weighing alternatives", sutra)
}
