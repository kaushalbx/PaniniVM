package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 8.2.99 प्रतिश्रवणे च: in answering a call or granting a request: गां मे देहि भोः — हन्त ते ददामि३. */
object PratishravaneCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.99",
    text = "प्रतिश्रवणे च",
    hindiExplanation = "प्रतिश्रवण (अभ्युपगम, प्रतिज्ञा, श्रवणाभिमुख्य) में वाक्य की टि को प्लुत होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820099,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.VARNA,
    stage = SutraStage.VOWEL_SANDHI,
    blocks = vowelSandhiBeforePluta,
), DerivationSutra, PlutaSutra {
    private val situations = setOf(DerivationalEnvironment.PRATISHRAVANA)

    private fun target(state: DerivationState) = sentenceFinalPluta(state, situations)

    override fun matches(context: DerivationState) = situations.any { context.env(it) } && target(context) != null

    override fun apply(context: DerivationState) = markPluta(context, requireNotNull(target(context)), "in answering", sutra)
}
