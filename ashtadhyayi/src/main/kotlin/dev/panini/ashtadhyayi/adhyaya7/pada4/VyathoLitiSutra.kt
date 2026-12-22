package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.4.68 व्यथो लिटि: before लिट् the abhyāsa of व्यथ् takes samprasāraṇa: विव्यथे. The व् keeps its place by 6.1.37 (Kāśikā).
 */
object VyathoLitiSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.68",
    text = "व्यथो लिटि",
    hindiExplanation = "लिट् परे रहते व्यथ् के अभ्यास को सम्प्रसारण होता है: विव्यथे।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740068,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun abhyasa(context: DerivationState): DerivationTerm? {
        if (sutra in context.appliedSutras || context.effectiveContext.rupa.lakara != Lakara.LIT || context.effectiveContext.requestedSanadi.isNotEmpty()) return null
        if (context.terms.none { it.kind == TermKind.DHATU && it.id != "abhyasa" && it.sourceDhatuId == "01.0868" }) return null
        val abhyasa = context.terms.firstOrNull { it.id == "abhyasa" } ?: return null
        return abhyasa.takeIf { context.samjnas.any { it.targetId == abhyasa.id && it.samjna == Samjna.ABHYASA } && it.varnas.getOrNull(1) == Vyanjana.YA }
    }

    override fun matches(context: DerivationState) = abhyasa(context) != null

    // 6.1.108 keeps the इ and drops the अ after it.
    override fun apply(context: DerivationState): DerivationChange = DerivationChange(
        context.replaceTermVarnaRange(requireNotNull(abhyasa(context)).id, 1, 2, listOf(Svara.I), emptyMap(), sutra), "7.4.68 gives the abhyāsa of व्यथ् samprasāraṇa.")
}
