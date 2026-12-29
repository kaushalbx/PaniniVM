package dev.panini.ashtadhyayi.adhyaya4.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 4.4.24 लवणाल्लुक्: after लवण the ठक् of 4.4.22 is lost, so nothing it would cause happens (1.1.63): लवणः सूपः, लवणं शाकम्.
 */
object LavanalLukSutra : Sutra<DerivationState, DerivationChange>(
    number = "4.4.24",
    text = "लवणाल्लुक्",
    hindiExplanation = "लवण से संसृष्ट अर्थ में आए ठक् का लुक् होता है।",
    type = SutraType.NITYA,
    chapter = 4,
    pada = 4,
    optional = false,
    kramaValue = 440024,
    role = SutraRole.Vidhi,
    action = SutraAction.LOPA,
    scope = SutraScope.DERIVATION,
    // The affix goes before it can cause anything.
    blocks = setOf("7.2.117", "7.2.118", "7.3.50"),
), DerivationSutra {
    private fun affix(state: DerivationState) = state.terms.lastOrNull()?.takeIf { affix ->
        state.context.requestedMeaning == DerivationalMeaning.SAMSRSHTA && affix.kind == TermKind.PRATYAYA && affix.upadesha == "ठक्" &&
            state.terms.first().surface == "लवण" }

    override fun matches(context: DerivationState) = affix(context) != null

    override fun apply(context: DerivationState) = DerivationChange(context.removeTerm(requireNotNull(affix(context)).id, sutra), "4.4.24: लुक् of ठक् after लवण.")
}
