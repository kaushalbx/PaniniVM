package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.4.90 दोषो णौ: the upadhā of दोष् is ऊ before णि: दूषयति (Kāśikā). Where the mind is what is spoiled, 6.4.91 gives a choice.
 */
object DoshoNauSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.90",
    text = "दोषो णौ",
    hindiExplanation = "णि परे रहते दोष् (दुष्) की उपधा को ऊ होता है: दूषयति।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640090,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? {
        val nic = context.terms.indexOfFirst { it.matchesAffix(SanadiAffix.NIC) }
        return context.terms.getOrNull(nic - 1)?.takeIf { it.sourceDhatuId == "04.0082" && it.varnas.getOrNull(1) == Svara.O && DerivationalEnvironment.CITTAVIRAGA !in context.effectiveContext.environments }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, 1, listOf(Svara.UU), sutra), "6.4.90 puts ऊ for the ओ of दोष् before णि.")
    }
}
