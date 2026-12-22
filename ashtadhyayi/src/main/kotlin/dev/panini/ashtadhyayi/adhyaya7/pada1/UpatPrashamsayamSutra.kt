package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.1.66 उपात् प्रशंसायाम्: after उप, when it is said in praise (`PRASHAMSA`), लभ् takes नुम् where a य-initial affix is to come: उपलम्भ्या भवता विद्या;
 * but उपलभ्यम् (Kāśikā).
 */
object UpatPrashamsayamSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.66",
    text = "उपात् प्रशंसायाम्",
    hindiExplanation = "प्रशंसा के अर्थ में उप के बाद लभ् को यकारादि प्रत्यय के विषय में नुम् होता है: उपलम्भ्या विद्या।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 1,
    optional = false,
    kramaValue = 710066,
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

    private fun applies(affix: DerivationTerm, upasargas: List<String>, context: DerivationState): Boolean = upasargas.lastOrNull() == "उप" && DerivationalEnvironment.PRASHAMSA in context.effectiveContext.environments && affix.upadesha in setOf("यत्", "ण्यत्")

    override fun matches(context: DerivationState) = site(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(site(context)).first
        return DerivationChange(context.replaceTermVarnaRange(root.id, root.varnas.lastIndex, 1, listOf(Vyanjana.MA, Vyanjana.BHA), mapOf(1 to 0), sutra),
            "NUM adds नुम् to ${root.surface} before the affix comes in, so its upadhā is no longer अ.".replace("NUM", sutra))
    }
}
