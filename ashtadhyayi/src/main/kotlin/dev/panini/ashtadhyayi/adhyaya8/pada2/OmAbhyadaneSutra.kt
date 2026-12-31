package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 8.2.87 ओमभ्यादाने: the ओम् that begins a recitation is pluta: ओ३म् अग्निमीळे पुरोहितम्; not ओमित्येतदक्षरम्. */
object OmAbhyadaneSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.87",
    text = "ओमभ्यादाने",
    hindiExplanation = "आरम्भ में ओम् को प्लुत होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820087,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.VARNA,
    stage = SutraStage.VOWEL_SANDHI,
    blocks = vowelSandhiBeforePluta,
), DerivationSutra, PlutaSutra {
    private val situations = setOf(DerivationalEnvironment.ABHYADANA)

    private fun target(state: DerivationState): DerivationTerm? =
        state.terms.firstOrNull { it.surface.isNotEmpty() }?.takeIf { it.word() == "ओम्".toVarnas() && unmarked(state, it) }

    override fun matches(context: DerivationState) = situations.any { context.env(it) } && target(context) != null

    override fun apply(context: DerivationState) = markPluta(context, requireNotNull(target(context)), "at the start of a recitation", sutra)
}
