package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.1.67 उपसर्गात् खल्घञोः: after an upasarga लभ् takes नुम् before खल् and घञ्: प्रलम्भः, विप्रलम्भः; without one लाभः (Kāśikā). 7.1.68 न सुदुर्भ्यां
 * केवलाभ्याम् keeps it from सु or दुर् standing alone: सुलाभः, दुर्लाभः, but सुप्रलम्भः.
 */
object UpasargatKhalGhanohSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.67",
    text = "उपसर्गात् खल्घञोः",
    hindiExplanation = "उपसर्ग के बाद लभ् को खल् और घञ् परे रहते नुम् होता है: प्रलम्भः; पर सु या दुर् अकेले हों तो नहीं (7.1.68): सुलाभः।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 1,
    optional = false,
    kramaValue = 710067,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.DHATU,
    blocks = setOf("7.2.116", "3.1.124"),
), DerivationSutra {
    private fun site(context: DerivationState): Pair<DerivationTerm, List<String>>? {
        if (sutra in context.appliedSutras) return null
        val index = context.terms.indexOfFirst { it.sourceDhatuId == "01.1130" && it.id != "abhyasa" && it.varnas.takeLast(2) == listOf(Svara.A, Vyanjana.BHA) }
        val affix = context.terms.getOrNull(index + 1)?.takeIf { it.kind == TermKind.PRATYAYA && it.upadesha in context.effectiveContext.requestedKrt } ?: return null
        val upasargas = context.terms.take(index).filter { term -> context.samjnas.any { it.targetId == term.id && it.samjna == Samjna.UPASARGA } }.map { it.upadesha ?: it.surface }
        return (context.terms[index] to upasargas).takeIf { applies(affix, upasargas, context) }
    }

    private fun applies(affix: DerivationTerm, upasargas: List<String>, context: DerivationState): Boolean = affix.upadesha in setOf("घञ्", "खल्") && upasargas.isNotEmpty() && upasargas !in listOf(listOf("सु"), listOf("दुर्"), listOf("दुस्"))

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(site(context)).first
        return DerivationChange(context.replaceTermVarnaRange(root.id, root.varnas.lastIndex, 1, listOf(Vyanjana.MA, Vyanjana.BHA), mapOf(1 to 0), sutra),
            "NUM adds नुम् to ${root.surface} before the affix comes in, so its upadhā is no longer अ.".replace("NUM", sutra))
    }
}
