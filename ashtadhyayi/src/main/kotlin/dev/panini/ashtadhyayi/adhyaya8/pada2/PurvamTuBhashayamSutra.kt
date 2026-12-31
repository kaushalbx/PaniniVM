package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 8.2.98 पूर्वं तु भाषायाम्: in ordinary speech only the first alternative is pluta: अहिर्नु३ रज्जुर्नु, लोष्ठो नु३ कपोतो नु. */
object PurvamTuBhashayamSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.98",
    text = "पूर्वं तु भाषायाम्",
    hindiExplanation = "भाषा में विचार्यमाण वाक्यों में से पूर्व की ही टि को प्लुत होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820098,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.VARNA,
    stage = SutraStage.VOWEL_SANDHI,
    blocks = vowelSandhiBeforePluta,
), DerivationSutra, PlutaSutra {
    private val situations = setOf(DerivationalEnvironment.VICARYAMANA)

    private fun target(state: DerivationState): DerivationTerm? {
        val alternatives = nuAlternatives(state)
        return alternatives.firstOrNull()?.takeIf { alternatives.size >= 2 && !state.env(DerivationalEnvironment.CHANDAS) && unmarked(state, it) }
    }

    override fun matches(context: DerivationState) = situations.any { context.env(it) } && target(context) != null

    override fun apply(context: DerivationState) = markPluta(context, requireNotNull(target(context)), "as the first alternative", sutra)
}
