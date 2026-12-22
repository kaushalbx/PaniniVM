package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.1.64 लभेश्च: before a vowel-initial affix other than शप् and लिट् लभ् takes नुम् too: लम्भयति, but लभते, लेभे (Kāśikā). Applied
 * here before णिच्; the kṛt words (लम्भकः), with their own rules 7.1.65–7.1.69, are not yet covered.
 */
object LabheshCaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.64",
    text = "लभेश्च",
    hindiExplanation = "शप् और लिट् को छोड़कर अजादि प्रत्यय परे रहते लभ् को नुम् होता है: लम्भयति।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 1,
    optional = false,
    kramaValue = 710064,
    role = SutraRole.Apavada,
    action = SutraAction.AGAMA,
    scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? {
        val nic = context.terms.indexOfFirst { it.matchesAffix(SanadiAffix.NIC) && !it.itProcessingPending }
        if (sutra in context.appliedSutras) return null
        // Before the vowel of a kṛt affix too: रम्भक, लम्भन.
        context.terms.zipWithNext().firstOrNull { (root, affix) -> root.sourceDhatuId == "01.1130" && root.varnas.lastOrNull() == Vyanjana.BHA &&
            affix.varnas.firstOrNull() is Svara && takesNumBeforeAcKrt(root, affix) }?.let { return it.first }
        if (nic < 1) return null
        return context.terms[nic - 1].takeIf { it.sourceDhatuId == "01.1130" && it.varnas.lastOrNull() == Vyanjana.BHA }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarnaRange(root.id, root.varnas.lastIndex, 1, listOf(Vyanjana.MA, Vyanjana.BHA), mapOf(1 to 0), sutra),
            "7.1.64 adds नुम् to ${root.surface} before the vowel of णि.")
    }
}
