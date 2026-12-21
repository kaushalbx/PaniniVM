package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.4.92 मितां ह्रस्वः: घटयति, शमयति, ज्ञपयति (Kāśikā). For a root with अ this package leaves the अ as it is (7.2.116); here the rule shortens the vowel of
 * चिञ् of the चुरादि gaṇa, after its vṛddhi or पुक्: चययति, चपयति.
 */
object MitamHrasvahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.92",
    text = "मितां ह्रस्वः",
    hindiExplanation = "मित् धातु की उपधा का णि परे ह्रस्व होता है: चपयति, चययति।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640092,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun site(context: DerivationState): DerivationTerm? {
        val nic = context.terms.indexOfFirst { it.matchesAffix(SanadiAffix.NIC) }
        if (nic < 1 || context.terms.any { it.itProcessingPending }) return null
        // With चङ् 7.4.1 shortens the same vowel: अचीचयत्, अचीचपत्.
        if (context.effectiveContext.rupa.lakara == Lakara.LUNG) return null
        return context.terms[nic - 1].takeIf { it.sourceDhatuId == "10.0124" && (it.varnas == "चै".toVarnas() || it.varnas == "चाप्".toVarnas()) }
    }

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(site(context))
        val short = if (root.varnas.size == 2) listOf(Svara.A, Vyanjana.YA) else listOf(Svara.A)
        return DerivationChange(context.replaceTermVarnaRange(root.id, 1, 1, short, emptyMap(), sutra), "6.4.92 shortens the upadhā of the मित् root before णि.")
    }
}
