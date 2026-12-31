package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 8.2.101 चिदिति चोपमार्थे प्रयुज्यमाने: with चित् meaning "like": अग्निचिद् भाया३त् (अग्निरिव भायात्). */
object CidUpamartheSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.101",
    text = "चिदिति चोपमार्थे प्रयुज्यमाने",
    hindiExplanation = "उपमा के अर्थ में चित् का प्रयोग होने पर वाक्य की टि को अनुदात्त प्लुत होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820101,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.VARNA,
    stage = SutraStage.VOWEL_SANDHI,
    blocks = vowelSandhiBeforePluta,
), DerivationSutra, PlutaSutra {
    override val plutaSvara = dev.panini.derivation.AccentType.ANUDATTA

    private val situations = setOf(DerivationalEnvironment.UPAMA)

    private fun target(state: DerivationState): DerivationTerm? =
        if (state.terms.none { it.word() == "चित्".toVarnas() || it.word() == "चिद्".toVarnas() }) null
        else sentenceFinalPluta(state, situations)

    override fun matches(context: DerivationState) = situations.any { context.env(it) } && target(context) != null

    override fun apply(context: DerivationState) = markPluta(context, requireNotNull(target(context)), "with चित् of comparison", sutra)
}
