package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 8.2.93 विभाषा पृष्टप्रतिवचने हेः: in answering a question, हि is optionally pluta: अकार्षं हि३ / अकार्षं हि. */
object HerPrshtaPrativacaneSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.93",
    text = "विभाषा पृष्टप्रतिवचने हेः",
    hindiExplanation = "पूछे गए प्रश्न के उत्तर में हि को विकल्प से प्लुत होता है।",
    type = SutraType.VIBHASHA,
    chapter = 8,
    pada = 2,
    optional = true,
    kramaValue = 820093,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.VARNA,
    stage = SutraStage.VOWEL_SANDHI,
    blocks = vowelSandhiBeforePluta,
), DerivationSutra, PlutaSutra {
    private val situations = setOf(DerivationalEnvironment.PRSHTA_PRATIVACANA)

    private val hi = "हि".toVarnas()

    private fun target(state: DerivationState) =
        state.terms.firstOrNull { it.word() == hi && unmarked(state, it) }

    override fun matches(context: DerivationState) = situations.any { context.env(it) } && target(context) != null

    override fun apply(context: DerivationState) = markPluta(context, requireNotNull(target(context)), "as the हि of an answer", sutra)
}
