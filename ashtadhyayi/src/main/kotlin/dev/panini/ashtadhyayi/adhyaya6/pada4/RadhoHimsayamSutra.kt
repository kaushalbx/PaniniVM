package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.adhyaya2.pada4.*
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.4.123 राधो हिंसायाम्: राध् meaning to hurt takes ए and loses the abhyāsa: अपरेधतुः, अपरेधिथ; otherwise रराधतुः (Kāśikā).
 * The sense is stated by the speaker (HIMSA).
 */
object RadhoHimsayamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.123",
    text = "राधो हिंसायाम्",
    hindiExplanation = "हिंसा अर्थ में राध् को कित् लिट् तथा सेट् थल् परे एत्व और अभ्यासलोप होता है: अपरेधतुः।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640123,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private val roots = setOf("राधँ")

    private fun root(context: DerivationState) = context.etvaRoot()
        ?.takeIf { sutra !in context.appliedSutras && it.listedRoot()?.upadesha in roots && context.effectiveContext.has(DerivationalEnvironment.HIMSA) }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState) =
        DerivationChange(context.withEtva(requireNotNull(root(context)), sutra), "6.4.123 gives the root ए and drops the abhyāsa.")
}
