package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 8.2.90 याज्यान्तः: in a sacrificial act, the ṭi at the end of the yājyā is pluta: स्तोमैर्विधेमाग्नया३इ (8.2.107). */
object YajyantahSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.90",
    text = "याज्यान्तः",
    hindiExplanation = "यज्ञकर्म में याज्या के अन्त की टि को प्लुत होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820090,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.VARNA,
    stage = SutraStage.VOWEL_SANDHI,
    blocks = vowelSandhiBeforePluta,
), DerivationSutra, PlutaSutra {
    private val situations = setOf(DerivationalEnvironment.YAJYANTA)

    private fun target(state: DerivationState) = sentenceFinalPluta(state, situations)

    override fun matches(context: DerivationState) = situations.any { context.env(it) } && target(context) != null

    override fun apply(context: DerivationState) = markPluta(context, requireNotNull(target(context)), "at the end of the yājyā", sutra)
}
