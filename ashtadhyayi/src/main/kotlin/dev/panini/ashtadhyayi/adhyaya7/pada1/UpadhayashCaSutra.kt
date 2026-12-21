package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.1.101 उपधायाश्च: कीर्तयति (Kāśikā). 8.2.78 then lengthens the इ.
 */
object UpadhayashCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.101",
    text = "उपधायाश्च",
    hindiExplanation = "धातु की उपधा के ॠ को इर् होता है: कीर्तयति।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 1,
    optional = false,
    kramaValue = 710101,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun index(context: DerivationState): Pair<DerivationTerm, Int>? {
        if ("7.4.7" in context.appliedSutras || dev.panini.ashtadhyayi.adhyaya7.pada4.UrRtSutra.matches(context)) return null
        val root = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return null
        // कॄत् is चुरादि, so its णिच् comes first, and 7.4.7 asks for that णि.
        if (root.gana == DhatuGana.CURADI && context.terms.none { it.matchesAffix(SanadiAffix.NIC) }) return null
        val at = root.varnas.lastIndex - 1
        return (root to at).takeIf { at > 0 && root.varnas[at] == Svara.RR && root.varnas.last() is Vyanjana && context.terms.getOrNull(context.terms.indexOf(root) + 1)?.let { it.kind == TermKind.PRATYAYA && it.sourceTingAffix == null && !it.itProcessingPending } == true }
    }

    override fun matches(context: DerivationState) = index(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val (root, at) = requireNotNull(index(context))
        return DerivationChange(context.replaceTermVarna(root.id, at, listOf(Svara.I, Vyanjana.RA), sutra), "7.1.101 puts इर् for the ॠ before the root's last consonant.")
    }
}
