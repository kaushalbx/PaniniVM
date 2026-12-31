package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 8.2.96 अङ्गयुक्तं तिङ् आकाङ्क्षम्: in a threat, a verb with अङ्ग that the sentence continues is pluta: अङ्ग कूज३, इदानीं ज्ञास्यसि जाल्म. */
object AngaYuktamTinSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.96",
    text = "अङ्गयुक्तं तिङ् आकाङ्क्षम्",
    hindiExplanation = "भर्त्सन में अङ्ग से युक्त साकाङ्क्ष तिङन्त को प्लुत होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820096,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.VARNA,
    stage = SutraStage.VOWEL_SANDHI,
    blocks = vowelSandhiBeforePluta,
), DerivationSutra, PlutaSutra {
    private val situations = setOf(DerivationalEnvironment.BHARTSANA)

    private fun target(state: DerivationState): DerivationTerm? {
        val words = state.terms.filter { it.surface.isNotEmpty() }
        return expectantTin(state) { i -> i > 0 && words[i - 1].word() == "अङ्ग".toVarnas() }
    }

    override fun matches(context: DerivationState) = situations.any { context.env(it) } && target(context) != null

    override fun apply(context: DerivationState) = markPluta(context, requireNotNull(target(context)), "as a verb with अङ्ग in a threat", sutra)
}
