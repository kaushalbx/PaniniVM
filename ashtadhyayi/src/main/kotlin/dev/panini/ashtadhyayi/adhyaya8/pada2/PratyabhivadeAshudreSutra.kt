package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 8.2.83 प्रत्यभिवादेऽशूद्रे: in answering a greeting, except to a śūdra. Kāśikā: आयुष्मानेधि देवदत्त३. */
object PratyabhivadeAshudreSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.83", text = "प्रत्यभिवादेऽशूद्रे",
    hindiExplanation = "शूद्र से भिन्न के प्रत्यभिवादन वाक्य की टि को प्लुत होता है।",
    type = SutraType.NITYA, chapter = 8, pada = 2, optional = false, kramaValue = 820083,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.VARNA,
    stage = SutraStage.VOWEL_SANDHI,
), DerivationSutra, PlutaSutra {
    private val situations = setOf(DerivationalEnvironment.PRATYABHIVADA)
    override fun matches(context: DerivationState) = sentenceFinalPluta(context, situations) != null
    override fun apply(context: DerivationState) =
        markPluta(context, requireNotNull(sentenceFinalPluta(context, situations)), "in answering a greeting", sutra)
}
