package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.1.65 आङो यि: after आङ्, लभ् takes नुम् where a य-initial affix is to come: आलम्भ्या गौः (Kāśikā). The नुम् comes before the affix, so the stem is
 * no longer अदुपध.
 */
object AngoYiSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.65",
    text = "आङो यि",
    hindiExplanation = "आङ् के बाद लभ् को यकारादि प्रत्यय के विषय में नुम् होता है: आलम्भ्या गौः।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 1,
    optional = false,
    kramaValue = 710065,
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

    private fun applies(affix: DerivationTerm, upasargas: List<String>, context: DerivationState): Boolean = upasargas.lastOrNull() in setOf("आङ्", "आ") && affix.upadesha in setOf("यत्", "ण्यत्")

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(site(context)).first
        return DerivationChange(context.replaceTermVarnaRange(root.id, root.varnas.lastIndex, 1, listOf(Vyanjana.MA, Vyanjana.BHA), mapOf(1 to 0), sutra),
            "NUM adds नुम् to ${root.surface} before the affix comes in, so its upadhā is no longer अ.".replace("NUM", sutra))
    }
}
