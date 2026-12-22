package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.3.41 स्फायो वः: the य् of स्फाय् is व् before णि: स्फावयति (Kāśikā).
 */
object SphayoVahSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.41",
    text = "स्फायो वः",
    hindiExplanation = "णि परे रहते स्फाय् के य् को व् होता है: स्फावयति।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 3,
    optional = false,
    kramaValue = 730041,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? {
        val nic = context.terms.indexOfFirst { it.matchesAffix(SanadiAffix.NIC) }
        return context.terms.getOrNull(nic - 1)?.takeIf { it.sourceDhatuId == "01.0560" && it.varnas.lastOrNull() == Vyanjana.YA }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Vyanjana.VA), sutra), "7.3.41 puts व् for the य् of स्फाय् before णि.")
    }
}
