package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 8.2.103 स्वरितमाम्रेडितेऽसूयासम्मतिकोपकुत्सनेषु: with envy, approval, anger or contempt, the word before its
 * repetition is (svarita) pluta: माणवक३ माणवक. The Kāśikā allows the unpluta repetition too, so it is optional.
 */
object SvaritamAmreditaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.103",
    text = "स्वरितमाम्रेडितेऽसूयासम्मतिकोपकुत्सनेषु",
    hindiExplanation = "असूया, सम्मति, कोप, कुत्सन में आम्रेडित परे होने पर पूर्व की टि को स्वरित प्लुत होता है।",
    type = SutraType.VIBHASHA,
    chapter = 8,
    pada = 2,
    optional = true,
    kramaValue = 820103,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.VARNA,
    stage = SutraStage.VOWEL_SANDHI,
    blocks = vowelSandhiBeforePluta,
), DerivationSutra, PlutaSutra {
    override val plutaSvara = dev.panini.derivation.AccentType.SVARITA

    private val situations = setOf(DerivationalEnvironment.ASUYA, DerivationalEnvironment.SAMMATI, DerivationalEnvironment.KOPA, DerivationalEnvironment.KUTSANA)

    private fun target(state: DerivationState): DerivationTerm? =
        state.terms.filter { it.surface.isNotEmpty() }.zipWithNext().firstOrNull { (a, b) -> a.word() == b.word() && unmarked(state, a) }?.first

    override fun matches(context: DerivationState) = situations.any { context.env(it) } && target(context) != null

    override fun apply(context: DerivationState) = markPluta(context, requireNotNull(target(context)), "before its repetition", sutra)
}
