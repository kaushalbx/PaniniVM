package dev.panini.ashtadhyayi.adhyaya6.pada1

import dev.panini.ashtadhyayi.adhyaya2.pada4.meansNic
import dev.panini.ashtadhyayi.adhyaya3.pada1.isBhavaKarman
import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.1.32 ह्वः सम्प्रसारणम्: before णि that has चङ् after it, ह्वे takes samprasāraṇa: अजूहवत्, अजूहवताम् (Kāśikā). It is stronger than the युक् of 7.3.37.
 */
object HvahSamprasaranamSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.1.32",
    text = "ह्वः सम्प्रसारणम्",
    hindiExplanation = "चङ् परे वाले णि के पहले ह्वे को सम्प्रसारण होता है: अजूहवत्।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 1,
    optional = false,
    kramaValue = 610032,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    blocks = setOf("6.1.45", "7.2.115", "7.3.37"),
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? {
        if (sutra in context.appliedSutras || !context.meansNic || context.effectiveContext.rupa.lakara != Lakara.LUNG || context.isBhavaKarman()) return null
        val nic = context.terms.indexOfFirst { it.matchesAffix(SanadiAffix.NIC) }
        return context.terms.getOrNull(nic - 1)?.takeIf { it.sourceDhatuId == "01.1163" && it.varnas.lastOrNull() == Svara.E }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarnaRange(root.id, 1, 2, listOf(Svara.U), emptyMap(), sutra), "6.1.32 gives samprasāraṇa to ${root.surface} before णि with चङ्, and 6.1.108 joins its vowels.")
    }
}
