package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.4.94 खचि ह्रस्वः: before णि followed by खच् the vowel before the last sound is short: द्विषंतप, परंतप, पुरंदर, युगंधर.
 */
object KhaciHrasvahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.94",
    text = "खचि ह्रस्वः",
    hindiExplanation = "खच् परे णि से पहले अङ्ग की उपधा ह्रस्व होती है: द्विषंतप, पुरंदर।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640094,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? {
        val khac = context.terms.lastOrNull()?.takeIf { it.id == "krt" && it.upadesha == "खच्" } ?: return null
        if (sutra in context.appliedSutras || "3.1.26" !in context.appliedSutras) return null
        return context.terms.takeWhile { it !== khac }.firstOrNull { it.kind == TermKind.DHATU }
            ?.takeIf { it.varnas.getOrNull(it.varnas.lastIndex - 1) == Svara.AA && it.varnas.last() is Vyanjana }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex - 1, listOf(Svara.A), sutra), "6.4.94 shortens the vowel before णि and खच्.")
    }
}
