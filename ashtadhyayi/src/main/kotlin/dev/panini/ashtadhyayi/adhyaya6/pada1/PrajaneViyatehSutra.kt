package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.55 प्रजने वीयतेः: when वी means making conceive (`PRAJANA`), its ई may be आ before णि: पुरोवातो गाः प्रवापयति, प्रवाययति (Kāśikā).
 */
object PrajaneViyatehSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.55",
    text = "प्रजने वीयतेः",
    hindiExplanation = "गर्भ ग्रहण कराने के अर्थ में णि परे रहते वी को विकल्प से आ होता है: गाः प्रवापयति, प्रवाययति।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 1,
    optional = true,
    kramaValue = 610055,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? {
        if (sutra in context.appliedSutras || DerivationalEnvironment.PRAJANA !in context.effectiveContext.environments) return null
        val nic = context.terms.indexOfFirst { it.matchesAffix(SanadiAffix.NIC) }
        return context.terms.getOrNull(nic - 1)?.takeIf { it.sourceDhatuId == "02.0043" && it.varnas.lastOrNull() in setOf(Svara.II, Svara.AI) } // वी, or वै after 7.2.115
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Svara.AA), sutra), "6.1.55 puts आ for the ई of वी before णि.")
    }

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "6.1.55 declined: the ई stays.", applied = false))
}
