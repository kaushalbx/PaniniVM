package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.4.91 वा चित्तविरागे: when a mind is spoiled (`CITTAVIRAGA`), the ऊ of 6.4.90 is optional: चित्तं दूषयति, चित्तं दोषयति (Kāśikā).
 */
object VaCittaviragaSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.91",
    text = "वा चित्तविरागे",
    hindiExplanation = "चित्त का विकार अर्थ हो तो णि परे रहते दोष् की उपधा को विकल्प से ऊ होता है: चित्तं दूषयति, चित्तं दोषयति।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 4,
    optional = true,
    kramaValue = 640091,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? {
        val nic = context.terms.indexOfFirst { it.matchesAffix(SanadiAffix.NIC) }
        return context.terms.getOrNull(nic - 1)?.takeIf { it.sourceDhatuId == "04.0082" && it.varnas.getOrNull(1) == Svara.O && DerivationalEnvironment.CITTAVIRAGA in context.effectiveContext.environments }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, 1, listOf(Svara.UU), sutra), "6.4.91 puts ऊ for the ओ of दोष् before णि.")
    }

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "6.4.91 declined: the ओ stays.", applied = false))
}
