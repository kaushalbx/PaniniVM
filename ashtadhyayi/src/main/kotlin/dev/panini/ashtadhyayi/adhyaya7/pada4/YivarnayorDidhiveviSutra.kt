package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.derivation.*
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.*

/** 7.4.53 यीवर्णयोर्दीधीवेव्योः: the final of दीधी and वेवी is dropped before य or an इ-vowel: दीधितः, वेवित्वा. */
object YivarnayorDidhiveviSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.53", text = "यीवर्णयोर्दीधीवेव्योः",
    hindiExplanation = "यकार और इवर्ण परे होने पर दीधी और वेवी के अन्त्य का लोप होता है।",
    type = SutraType.NITYA, chapter = 7, pada = 4, optional = false, kramaValue = 740053,
    role = SutraRole.Vidhi, action = SutraAction.LOPA, scope = SutraScope.DHATU,
    stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    private fun root(context: DerivationState): DerivationTerm? {
        val index = context.terms.indexOfFirst { it.kind == TermKind.DHATU && it.id != "abhyasa" }
        val root = context.terms.getOrNull(index) ?: return null
        val upadesha = root.sourceDhatuId?.let { dev.panini.dhatupatha.DhatuPatha.find(it)?.upadesha } ?: root.upadesha
        if (upadesha !in setOf("दीधीङ्", "वेवीङ्") || root.varnas.lastOrNull() != Svara.II) return null
        // The ending इट् is replaced by ए or ऐ (3.4.79, 3.4.93) save in लङ् and लिङ्, so it is no इ-vowel here: दीध्ये, दिदीध्ये.
        if (context.effectiveContext.rupa.lakara in setOf(dev.panini.core.Lakara.LIT, dev.panini.core.Lakara.LAT, dev.panini.core.Lakara.LOT) && context.terms.last().sourceTingAffix == dev.panini.core.TingAffix.IT) return null
        if (context.terms.getOrNull(index + 1)?.let { it.matchesAffix(dev.panini.core.KrtAffix.LYUT) || it.matchesAffix(dev.panini.core.KrtAffix.ANIYAR) } == true) return null // the यु is अन: दीध्यन
        val next = context.terms.drop(index + 1).flatMap { it.varnas }.firstOrNull()
        return root.takeIf { next == Vyanjana.YA || next == Svara.I || next == Svara.II }
    }

    override fun matches(context: DerivationState) = root(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.deleteTermVarnas(root.id, root.varnas.lastIndex, 1, sutra),
            "7.4.53 drops the final ई of दीधी/वेवी before य or इ.")
    }
}
