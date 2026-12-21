package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.2.71 अञ्जेः सिचि: आञ्जीत्, आञ्जिष्टाम्, आञ्जिषुः; elsewhere 7.2.44 makes the इट् optional (अङ्क्ता, अञ्जिता; Kāśikā).
 */
object AnjehSiciSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.71",
    text = "अञ्जेः सिचि",
    hindiExplanation = "अञ्ज् से परे सिच् को नित्य इट् होता है: आञ्जीत्, आञ्जिष्टाम्।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 2,
    optional = false,
    kramaValue = 720071,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    internal fun governs(context: DerivationState): Boolean = context.effectiveContext.requestedSanadi.isEmpty() &&
        context.terms.any { it.kind == TermKind.DHATU && it.sourceDhatuId == "07.0021" }

    private fun index(context: DerivationState): Int? {
        if (!governs(context) || context.allEffectiveTerms.any { it.id == "it-agama" }) return null
        return context.terms.indexOfFirst { it.upadesha == "सिँच्" && it.varnas.isNotEmpty() }.takeIf { it > 0 && context.terms[it - 1].kind == TermKind.DHATU }
    }

    override fun matches(context: DerivationState) = index(context) != null

    override fun apply(context: DerivationState) =
        DerivationChange(context.insertKvasuIt(requireNotNull(index(context)), sutra), "7.2.71 gives the सिच् after अञ्ज् its इट्.")
}
