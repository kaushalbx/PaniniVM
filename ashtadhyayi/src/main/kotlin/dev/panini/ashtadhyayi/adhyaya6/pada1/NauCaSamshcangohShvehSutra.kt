package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.adhyaya2.pada4.meansNic
import dev.panini.ashtadhyayi.adhyaya3.pada1.isBhavaKarman
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.31 णौ च संश्चङोः, with विभाषा श्वेः from 6.1.30: before णि that has चङ् after it, श्वि may take samprasāraṇa: अशूशवत्, अशिश्वयत् (Kāśikā). It comes before the vṛddhi.
 */
object NauCaSamshcangohShvehSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.31",
    text = "णौ च संश्चङोः",
    hindiExplanation = "चङ् परे वाले णि के पहले श्वि को विकल्प से सम्प्रसारण होता है: अशूशवत्, अशिश्वयत्।",
    type = SutraType.VIBHASHA,
    chapter = 6,
    pada = 1,
    optional = true,
    kramaValue = 610031,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    blocks = setOf("7.2.115"),
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? {
        if (sutra in context.appliedSutras || !context.meansNic || context.effectiveContext.rupa.lakara != Lakara.LUNG || context.isBhavaKarman()) return null
        val nic = context.terms.indexOfFirst { it.matchesAffix(SanadiAffix.NIC) }
        return context.terms.getOrNull(nic - 1)?.takeIf { it.sourceDhatuId == "01.1165" && it.varnas.lastOrNull() == Svara.I }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarnaRange(root.id, 1, 2, listOf(Svara.U), emptyMap(), sutra), "6.1.31 gives samprasāraṇa to ${root.surface} before णि with चङ्, and 6.1.108 joins its vowels.")
    }

    override fun applyAll(state: DerivationState): List<DerivationChange> =
        listOf(apply(state), DerivationChange(state, "6.1.31 declined: no samprasāraṇa.", applied = false))
}
