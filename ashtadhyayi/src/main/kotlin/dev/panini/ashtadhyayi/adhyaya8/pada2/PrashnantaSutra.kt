package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 8.2.100 अनुदात्तं प्रश्नान्ताभिपूजितयोः: at the end of a question, or in praise: …अग्निभूता३इ. */
object PrashnantaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.100",
    text = "अनुदात्तं प्रश्नान्ताभिपूजितयोः",
    hindiExplanation = "प्रश्न के अन्त में और अभिपूजित में वाक्य की टि को अनुदात्त प्लुत होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820100,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.VARNA,
    stage = SutraStage.VOWEL_SANDHI,
    blocks = vowelSandhiBeforePluta,
), DerivationSutra, PlutaSutra {
    override val plutaSvara = dev.panini.derivation.AccentType.ANUDATTA

    private val situations = setOf(DerivationalEnvironment.PRASHNANTA, DerivationalEnvironment.ABHIPUJITA)

    private fun target(state: DerivationState) = sentenceFinalPluta(state, situations)

    override fun matches(context: DerivationState) = situations.any { context.env(it) } && target(context) != null

    override fun apply(context: DerivationState) = markPluta(context, requireNotNull(target(context)), "at the end of a question or in praise", sutra)
}
