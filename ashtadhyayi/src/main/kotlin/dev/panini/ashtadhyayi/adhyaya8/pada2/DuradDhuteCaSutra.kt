package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 8.2.84 दूराद्धूते च: also in calling from afar. Kāśikā: आगच्छ भो माणवक देवदत्त३. 8.2.107 does not split it. */
object DuradDhuteCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.84", text = "दूराद्धूते च",
    hindiExplanation = "दूर से बुलाने में वाक्य की टि को प्लुत होता है।",
    type = SutraType.NITYA, chapter = 8, pada = 2, optional = false, kramaValue = 820084,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.VARNA,
    stage = SutraStage.VOWEL_SANDHI,
), DerivationSutra, PlutaSutra {
    private val situations = setOf(DerivationalEnvironment.DURAD_DHUTA)
    override fun matches(context: DerivationState) = context.terms.none { it.word() in haiHe } && sentenceFinalPluta(context, situations) != null
    override fun apply(context: DerivationState) =
        markPluta(context, requireNotNull(sentenceFinalPluta(context, situations)), "in calling from afar", sutra)
}
