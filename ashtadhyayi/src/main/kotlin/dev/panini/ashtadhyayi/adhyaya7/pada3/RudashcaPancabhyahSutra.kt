package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.core.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.3.98 रुदश्च पञ्चभ्यः: after these five a sārvadhātuka of one consonant takes ईट्: अरोदीत्, अरोदीः, अस्वपीत्, अजक्षीत् (Kāśikā). By 7.3.99 अड् गार्ग्यगालवयोः it
 * takes अट् in the view of Gārgya and Gālava: अरोदत्, अस्वपत्; the two are given together here.
 */
object RudashcaPancabhyahSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.98",
    text = "रुदश्च पञ्चभ्यः",
    hindiExplanation = "रुदादि पाँच से परे अपृक्त हलादि सार्वधातुक को ईट् होता है: अरोदीत्, अस्वपीत्।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 3,
    optional = false,
    kramaValue = 730098,
    role = SutraRole.Vidhi,
    action = SutraAction.AGAMA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    private fun affix(context: DerivationState): DerivationTerm? {
        if (sutra in context.appliedSutras || "2.4.72" !in context.appliedSutras || context.effectiveContext.requestedSanadi.isNotEmpty()) return null
        val index = context.terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" && it.sourceDhatuId in setOf("02.0062", "02.0063", "02.0064", "02.0065", "02.0066") }
        val affix = context.terms.getOrNull(index + 1)?.takeIf { index >= 0 && index + 1 == context.terms.lastIndex && it.kind == TermKind.PRATYAYA && !it.itProcessingPending } ?: return null
        return affix.takeIf { context.effectiveContext.rupa.lakara == Lakara.LANG && it.sourceTingAffix in setOf(TingAffix.TIP, TingAffix.SIP) && it.varnas.size == 1 }
    }

    override fun matches(context: DerivationState) = affix(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val affix = requireNotNull(affix(context))
        return DerivationChange(context.replaceTermVarna(affix.id, 0, listOf(Svara.II, affix.varnas.first()), sutra), "7.3.98 adds ईट् to the ending.")
    }

    override val hasAlternatives = true

    override fun applyAll(state: DerivationState): List<DerivationChange> {
        val affix = requireNotNull(affix(state))
        return listOf(apply(state), DerivationChange(state.replaceTermVarna(affix.id, 0, listOf(Svara.A, affix.varnas.first()), "7.3.99"), "7.3.99 अड् गार्ग्यगालवयोः adds अट् to the ending (the other option)."))
    }
}
