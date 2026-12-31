package dev.panini.ashtadhyayi.adhyaya8.pada2

import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 8.2.88 ये यज्ञकर्मणि: in a sacrificial act ये is pluta; the Kāśikā allows it only in ये३ यजामहे. */
object YeYajnakarmaniSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.2.88",
    text = "ये यज्ञकर्मणि",
    hindiExplanation = "यज्ञकर्म में (ये यजामहे में) ये को प्लुत होता है।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 2,
    optional = false,
    kramaValue = 820088,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.VARNA,
    stage = SutraStage.VOWEL_SANDHI,
    blocks = vowelSandhiBeforePluta,
), DerivationSutra, PlutaSutra {
    private val situations = setOf(DerivationalEnvironment.YAJNAKARMA)

    private fun target(state: DerivationState): DerivationTerm? =
        state.terms.zipWithNext().firstOrNull { (ye, next) -> ye.word() == "ये".toVarnas() && next.word() == "यजामहे".toVarnas() && unmarked(state, ye) }?.first

    override fun matches(context: DerivationState) = situations.any { context.env(it) } && target(context) != null

    override fun apply(context: DerivationState) = markPluta(context, requireNotNull(target(context)), "in ये यजामहे", sutra)
}
