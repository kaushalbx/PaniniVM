package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.1.63 रभेरशब्लिटोः (अचि from 7.1.61): before a vowel-initial affix other than शप् and लिट् रभ् takes नुम्: आरम्भयति, but आरभते, आरेभे
 * (Kāśikā). Applied here before णिच्; the kṛt words (आरम्भकः) are not yet covered. The nasal is written म् at once (8.3.24, 8.4.58).
 */
object RabherAshablitohSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.63",
    text = "रभेरशब्लिटोः",
    hindiExplanation = "शप् और लिट् को छोड़कर अजादि प्रत्यय परे रहते रभ् को नुम् होता है: आरम्भयति।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 1,
    optional = false,
    kramaValue = 710063,
    role = SutraRole.Apavada,
    action = SutraAction.AGAMA,
    scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? {
        val nic = context.terms.indexOfFirst { it.matchesAffix(SanadiAffix.NIC) && !it.itProcessingPending }
        if (sutra in context.appliedSutras) return null
        // Before the vowel of a kṛt affix too: रम्भक, लम्भन.
        context.terms.zipWithNext().firstOrNull { (root, affix) -> root.sourceDhatuId == "01.1129" && root.varnas.lastOrNull() == Vyanjana.BHA &&
            affix.varnas.firstOrNull() is Svara && takesNumBeforeAcKrt(root, affix) }?.let { return it.first }
        if (nic < 1) return null
        return context.terms[nic - 1].takeIf { it.sourceDhatuId == "01.1129" && it.varnas.lastOrNull() == Vyanjana.BHA }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarnaRange(root.id, root.varnas.lastIndex, 1, listOf(Vyanjana.MA, Vyanjana.BHA), mapOf(1 to 0), sutra),
            "7.1.63 adds नुम् to ${root.surface} before the vowel of णि.")
    }
}

/** रध्, जभ् (7.1.61), रभ् (7.1.63) and लभ् (7.1.64) before a kṛt affix that begins with a vowel; लभ् with घञ् only after an upasarga (प्रलम्भ), which 7.1.67 sees to. */
internal fun takesNumBeforeAcKrt(root: DerivationTerm, affix: DerivationTerm): Boolean {
    if (!affix.matchesAnyAffix(KrtAffix.NVUL, KrtAffix.GHAN, KrtAffix.LYUT, KrtAffix.ANIYAR)) return false
    return RadhijabhorAciSutra.isNumRoot(root) || root.sourceDhatuId == "01.1129" || root.sourceDhatuId == "01.1130" && !affix.matchesAffix(KrtAffix.GHAN)
}
