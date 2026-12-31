package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 8.2.104 क्षियाशीःप्रैषेषु तिङ् आकाङ्क्षम्: in reproach, blessing or command, a verb the sentence continues is pluta: कटं कुरु३ ग्रामं च गच्छ. */
object KshiyashihPraisheshuSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.104",
    text = "क्षियाशीःप्रैषेषु तिङ् आकाङ्क्षम्",
    hindiExplanation = "क्षिया, आशीः, प्रैष में साकाङ्क्ष तिङन्त को स्वरित प्लुत होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820104,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.VARNA,
    stage = SutraStage.VOWEL_SANDHI,
    blocks = vowelSandhiBeforePluta,
), DerivationSutra, PlutaSutra {
    override val plutaSvara = dev.panini.derivation.AccentType.SVARITA

    private val situations = setOf(DerivationalEnvironment.KSHIYA, DerivationalEnvironment.ASHIH, DerivationalEnvironment.PRAISHA)

    private fun target(state: DerivationState) = expectantTin(state)

    override fun matches(context: DerivationState) = situations.any { context.env(it) } && target(context) != null

    override fun apply(context: DerivationState) = markPluta(context, requireNotNull(target(context)), "as a verb awaiting its sequel", sutra)
}
