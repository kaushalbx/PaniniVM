package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.3.113 साढ्यै साढ्वा साढेति निगमे: in the Veda सह् with क्त्वा is साढ्वा or, with ध्यै for the affix, साढ्यै, and with तृच् साढा, without the ओ of 6.3.112. In ordinary
 * speech सोढ्वा, सोढा.
 */
object SadhyaiSadhvaSadhetiNigameSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.3.113",
    text = "साढ्यै साढ्वा साढेति निगमे",
    hindiExplanation = "वेद में सह् के क्त्वा और तृच् रूपों में ओकार न होकर आकार होता है: साढ्वा, साढ्यै, साढा।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 3,
    optional = false,
    kramaValue = 630113,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.VARNA,
    stage = SutraStage.SANDHI,
), DerivationSutra {
    internal fun target(state: DerivationState): Pair<DerivationTerm, Int>? = if (DerivationalEnvironment.CHANDAS !in state.context.environments) null
        else SahivahorodavarnasyaSutra.site(state)?.takeIf { (root, _) -> root.varnas.firstOrNull() == Vyanjana.SA && affix(state)?.upadesha in setOf("क्त्वा", "तृच्") }

    private fun affix(state: DerivationState) = state.terms.lastOrNull { it.kind == TermKind.PRATYAYA }

    override val hasAlternatives = true
    override fun matches(context: DerivationState) = sutra !in context.appliedSutras && target(context) != null
    override fun apply(context: DerivationState) = applyAll(context).first()
    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val (root, index) = requireNotNull(target(state))
        val long = state.replaceTermVarna(root.id, index, listOf(Svara.AA), sutra)
        val affix = requireNotNull(affix(state))
        return listOfNotNull(DerivationChange(long, "6.3.113 gives आ in ${root.surface}, not ओ."),
            if (affix.upadesha != "क्त्वा") null else DerivationChange(long.replaceTermVarnaRange(affix.id, 0, affix.varnas.size, listOf(Vyanjana.DDHA, Vyanjana.YA, Svara.AI), emptyMap(), sutra),
                "6.3.113 gives आ and ध्यै for क्त्वा."))
    }
}
