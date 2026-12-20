package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.core.Lakara
import dev.panini.core.TingAffix
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 8.3.78: इणः षीध्वंलुङ्लिटां धोऽङ्गात्. */
object InahShidhvamLunglitamDhoAngatSutra : Sutra<DerivationState, DerivationChange>(
    number = "8.3.78",
    text = "इणः षीध्वंलुङ्लिटां धोऽङ्गात्",
    hindiExplanation = "इण्-अन्त अङ्ग के बाद षीध्वम्, लुङ् और लिट् के ध् को ढ् आदेश होता है: च्योषीढ्वम्, अच्योढ्वम्, चकृढ्वे।",
    type = SutraType.NITYA,
    chapter = 8,
    pada = 3,
    optional = false,
    kramaValue = 830078,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.PRATYAYA,
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        val lakara = context.effectiveContext.rupa.lakara
        if (lakara == Lakara.LIT || lakara == Lakara.LUNG) return inantaBeforeDh(context) && context.terms.none { it.upadesha == "इट्" } &&
            context.droppedTerms.none { it.upadesha == "इट्" }
        if (lakara != Lakara.LING) return false
        val ending = context.terms.lastOrNull() ?: return false
        if (ending.upadesha != TingAffix.DHVAM.upadesha || ending.varnas.firstOrNull() != Vyanjana.DHA) return false
        val endingIndex = context.terms.lastIndex
        val angaVarnas = context.terms.take(endingIndex).flatMap { it.varnas }
        return angaVarnas.takeLast(2) == listOf(Vyanjana.SSA, Svara.II)
    }

    /** The लिट् or लुङ् ध्व stands after a sound of इण् (any vowel but अ, आ; य्, व्, र्, ल्, ह्). */
    internal fun inantaBeforeDh(context: DerivationState): Boolean {
        val ending = context.terms.lastOrNull() ?: return false
        if (ending.sourceTingAffix != TingAffix.DHVAM || ending.varnas.firstOrNull() != Vyanjana.DHA) return false
        val before = context.terms.dropLast(1).flatMap { it.varnas }
        // The इट् itself does not count (निन्य् + इ + ध्वे); it may have joined the root already.
        val last = if (context.allEffectiveTerms.any { it.upadesha == "इट्" } || context.droppedTerms.any { it.upadesha == "इट्" }) before.dropLast(1).lastOrNull() else before.lastOrNull()
        return last in inVarnas
    }

    private val inVarnas: Set<dev.panini.shiksha.Varna> = dev.panini.shiksha.Svara.entries.toSet<dev.panini.shiksha.Varna>() -
        setOf(dev.panini.shiksha.Svara.A, dev.panini.shiksha.Svara.AA) +
        setOf(Vyanjana.YA, Vyanjana.VA, Vyanjana.RA, Vyanjana.LA, Vyanjana.HA)

    override fun apply(context: DerivationState): DerivationChange {
        val ending = context.terms.last()
        return DerivationChange(
            context.replaceTermVarna(ending.id, 0, listOf(Vyanjana.DDHA), sutra),
            "8.3.78 substitutes ढ् for the ध् of षीध्वम् after the aṅga.",
        )
    }
}
