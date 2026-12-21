package dev.panini.ashtadhyayi.adhyaya3.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 3.1.52 अस्यतिवक्तिख्यातिभ्योऽङ्: after अस् (क्षेपणे), वच् (also for ब्रू) and ख्या (also for चक्षिङ्) च्लि becomes अङ्, in both padas:
 * अवोचत्, आख्यत्, पर्यास्थत (Kāśikā).
 */
object AsyativaktikhyatibhyoAngSutra : Sutra<DerivationState, DerivationChange>(
    number = "3.1.52",
    text = "अस्यतिवक्तिख्यातिभ्योऽङ्",
    hindiExplanation = "अस् (असुँ), वच् और ख्या के बाद च्लि को अङ् आदेश होता है: अवोचत्, आख्यत्।",
    type = SutraType.NITYA,
    chapter = 3,
    pada = 1,
    optional = false,
    kramaValue = 310052,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    private fun site(context: DerivationState) = context.cliSite()?.takeIf { it.id == "04.0106" || it.root.varnas in listOf("वच्".toVarnas(), "ख्या".toVarnas()) }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState) =
        DerivationChange(context.replaceCli(requireNotNull(site(context)).cli, "अङ्", sutra), "3.1.52 substitutes अङ् for च्लि.")
}
