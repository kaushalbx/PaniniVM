package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.4.10 ऋतश्च संयोगादेर्गुणः: before लिट् an aṅga that begins with a conjunct and ends in ऋ takes guṇa even before the kit
 * endings, as does कृ with सुट् (vārttika संयोगोपधग्रहणं कृञर्थम्: संचस्करतुः): सस्मरतुः, सस्वरतुः, दध्वरतुः. Before णल् vṛddhi comes first: सस्मार (Kāśikā).
 */
object RtashCaSamyogaderGunahSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.10",
    text = "ऋतश्च संयोगादेर्गुणः",
    hindiExplanation = "लिट् परे रहते संयोगादि ऋकारान्त अङ्ग को गुण होता है: सस्मरतुः, सस्वरतुः।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740010,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun target(context: DerivationState): DerivationTerm? {
        if (context.effectiveContext.rupa.lakara != Lakara.LIT || sutra in context.appliedSutras || context.terms.none { it.id == "abhyasa" }) return null
        val root = context.terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return null
        if (root.varnas.lastOrNull() != Svara.R || !(root.varnas.getOrNull(0) is Vyanjana && root.varnas.getOrNull(1) is Vyanjana ||
                with(dev.panini.ashtadhyayi.adhyaya7.pada2.KrsrbhrvrstudrusrusruvoLitiSutra) { context.isSasutKr(root) })) return null
        val ending = context.terms.last()
        if (ending.kind != TermKind.PRATYAYA || ending.sourceTingAffix == null || ending.upadesha == "णल्" || ending.itProcessingPending) return null
        return root.takeIf { context.appliedSutras.any { it == "3.4.82" || it == "3.4.81" || it == "3.4.79" || it == "3.4.80" } }
    }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(target(context))
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Svara.A, Vyanjana.RA), sutra), "7.4.10 gives ${root.surface} guṇa in लिट्.")
    }
}
