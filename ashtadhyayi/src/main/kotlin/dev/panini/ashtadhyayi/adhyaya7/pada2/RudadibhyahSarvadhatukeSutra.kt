package dev.panini.ashtadhyayi.adhyaya7.pada2

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.2.76 रुदादिभ्यः सार्वधातुके: after रुद्, स्वप्, श्वस्, अन् and जक्ष् a sārvadhātuka that begins with a वल् takes इट्: रोदिति, स्वपिति, श्वसिति, प्राणिति, जक्षिति;
 * but रुदन्ति, जागर्ति (Kāśikā). An ending of one consonant takes ईट् or अट् instead (7.3.98, 7.3.99).
 */
object RudadibhyahSarvadhatukeSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.2.76",
    text = "रुदादिभ्यः सार्वधातुके",
    hindiExplanation = "रुद्, स्वप्, श्वस्, अन्, जक्ष् से परे वलादि सार्वधातुक को इट् होता है: रोदिति, स्वपिति, श्वसिति।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 2,
    optional = false,
    kramaValue = 720076,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    private fun affix(context: DerivationState): DerivationTerm? {
        if (sutra in context.appliedSutras || "2.4.72" !in context.appliedSutras || context.effectiveContext.requestedSanadi.isNotEmpty()) return null
        val index = context.terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" && it.sourceDhatuId in setOf("02.0062", "02.0063", "02.0064", "02.0065", "02.0066") }
        val affix = context.terms.getOrNull(index + 1)?.takeIf { index >= 0 && index + 1 == context.terms.lastIndex && it.kind == TermKind.PRATYAYA && !it.itProcessingPending } ?: return null
        return affix.takeIf { it.varnas.firstOrNull().let { first -> first is Vyanjana && first != Vyanjana.YA && first != Vyanjana.JHA } && !(context.effectiveContext.rupa.lakara == Lakara.LANG && it.sourceTingAffix in setOf(TingAffix.TIP, TingAffix.SIP)) }
    }

    override fun matches(context: DerivationState) = affix(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val affix = requireNotNull(affix(context))
        return DerivationChange(context.replaceTermVarna(affix.id, 0, listOf(Svara.I, affix.varnas.first()), sutra), "7.2.76 adds इट् to the ending.")
    }
}
