package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 8.2.105 अनन्त्यस्यापि प्रश्नाख्यानयोः: in a question or a report, every word's ṭi is pluta: अगम३ः पूर्वा३न् ग्रामा३न् अग्निभूता३इ. */
object AnantyasyapiSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.105",
    text = "अनन्त्यस्यापि प्रश्नाख्यानयोः",
    hindiExplanation = "प्रश्न और आख्यान में अनन्त्य पद की टि को भी स्वरित प्लुत होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820105,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.VARNA,
    stage = SutraStage.VOWEL_SANDHI,
    blocks = vowelSandhiBeforePluta,
), DerivationSutra, PlutaSutra {
    override val plutaSvara = dev.panini.derivation.AccentType.SVARITA

    private val situations = setOf(DerivationalEnvironment.PRASHNANTA, DerivationalEnvironment.AKHYANA)

    private fun target(state: DerivationState): DerivationTerm? =
        state.terms.firstOrNull { it.surface.isNotEmpty() && unmarked(state, it) }

    override fun matches(context: DerivationState) = situations.any { context.env(it) } && target(context) != null

    override fun apply(context: DerivationState) = markPluta(context, requireNotNull(target(context)), "in a question or report", sutra)
}
