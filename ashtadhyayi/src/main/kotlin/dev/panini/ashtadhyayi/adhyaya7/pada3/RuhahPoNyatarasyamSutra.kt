package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.3.43 रुहः पोऽन्यतरस्याम्: before णि the ह् of रुह् is optionally प्: व्रीहीन् रोपयति or रोहयति (Kāśikā).
 */
object RuhahPoNyatarasyamSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.43",
    text = "रुहः पोऽन्यतरस्याम्",
    hindiExplanation = "णि परे रहते रुह् के ह् को विकल्प से प् होता है: रोपयति, रोहयति।",
    type = SutraType.VIBHASHA,
    chapter = 7,
    pada = 3,
    optional = true,
    kramaValue = 730043,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    override val appliesByDefault = false

    private fun root(context: DerivationState): DerivationTerm? {
        val nic = context.terms.indexOfFirst { it.matchesAffix(SanadiAffix.NIC) }
        if (nic < 1 || context.terms.any { it.id == "abhyasa" }) return null
        return context.terms[nic - 1].takeIf { it.sourceDhatuId == "01.0995" && it.varnas.lastOrNull() == Vyanjana.HA }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Vyanjana.PA), sutra), "7.3.43 replaces the ह् of रुह् with प् before णि.")
    }

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "7.3.43 declined: रुह् keeps its ह्.", applied = false))
}
