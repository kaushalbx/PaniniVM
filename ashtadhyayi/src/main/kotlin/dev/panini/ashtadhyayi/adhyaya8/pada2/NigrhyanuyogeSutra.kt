package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 8.2.94 निगृह्यानुयोगे च: repeating an opponent's claim as a question, to refute it; optional (विभाषा, from 8.2.93): अद्य श्राद्धमित्यात्थ३ / इत्यात्थ. */
object NigrhyanuyogeSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.94",
    text = "निगृह्यानुयोगे च",
    hindiExplanation = "निग्रह करके अनुयोग में वाक्य की टि को प्लुत होता है।",
    type = SutraType.VIBHASHA,
    chapter = 8,
    pada = 2,
    optional = true,
    kramaValue = 820094,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.VARNA,
    stage = SutraStage.VOWEL_SANDHI,
    blocks = vowelSandhiBeforePluta,
), DerivationSutra, PlutaSutra {
    private val situations = setOf(DerivationalEnvironment.NIGRHYANUYOGA)

    private fun target(state: DerivationState) = sentenceFinalPluta(state, situations)

    override fun matches(context: DerivationState) = situations.any { context.env(it) } && target(context) != null

    override fun apply(context: DerivationState) = markPluta(context, requireNotNull(target(context)), "in questioning to refute", sutra)
}
