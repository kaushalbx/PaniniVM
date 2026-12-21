package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.54 चिस्फुरोर्णौ: चापयति, चाययति; स्फारयति, स्फोरयति (Kāśikā). The एच् it replaces is the one the root's vowel would become before णि.
 */
object CisphurorNauSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.54",
    text = "चिस्फुरोर्णौ",
    hindiExplanation = "चि और स्फुर् के स्वर को णि परे विकल्प से आ होता है: चापयति/चाययति, स्फारयति/स्फोरयति।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 1,
    optional = true,
    kramaValue = 610054,
    role = SutraRole.Apavada,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    override val appliesByDefault = false

    private fun root(context: DerivationState): DerivationTerm? {
        val nic = context.terms.indexOfFirst { it.matchesAffix(SanadiAffix.NIC) && !it.itProcessingPending }
        return context.terms.getOrNull(nic - 1)?.takeIf { it.kind == TermKind.DHATU && it.varnas in setOf("चि".toVarnas(), "स्फुर्".toVarnas()) &&
            it.sourceDhatuId in setOf("05.0005", "10.0124", "06.0121") }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.indexOfFirst { it is Svara }, listOf(Svara.AA), sutra),
            "6.1.54 puts आ for the root's एच् before णि.")
    }

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "6.1.54 declined: the root keeps its vowel.", applied = false))
}
