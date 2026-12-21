package dev.panini.ashtadhyayi.adhyaya8.pada3

import dev.panini.derivation.isAshirling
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
        return (lakara == Lakara.LIT || lakara == Lakara.LUNG || lakara == Lakara.LING) && !hasIt(context) && inantaBeforeDh(context)
    }

    private fun hasIt(context: DerivationState) = (context.allEffectiveTerms + context.droppedTerms).any { it.upadesha == "इट्" && it.sourceTingAffix == null }

    /** The aṅga before the ध् of षीध्वम्, लुङ् or लिट् ends in a sound of इण् (any vowel but अ, आ; य्, व्, र्, ल्, ह्); an इट् is not counted. */
    internal fun inantaBeforeDh(context: DerivationState): Boolean {
        val ending = context.terms.lastOrNull() ?: return false
        if (ending.sourceTingAffix != TingAffix.DHVAM && ending.upadesha != TingAffix.DHVAM.upadesha || ending.varnas.firstOrNull() != Vyanjana.DHA) return false
        var before = context.terms.dropLast(1).flatMap { it.varnas }
        if (context.effectiveContext.rupa.lakara == Lakara.LING) {
            // अर्थवद्ग्रहणात्: षीध्वम् with a स् of its own, which only āśīrliṅ has: द्विषीध्वम्, परिवेविषीध्वम् (Kāśikā).
            if (!context.effectiveContext.isAshirling) return false
            if (before.lastOrNull() != Svara.II || before.getOrNull(before.size - 2) !in setOf(Vyanjana.SA, Vyanjana.SSA)) return false
            before = before.dropLast(2)
        }
        // The इट् may have joined the root already (निन्य् + इ + ध्वे).
        return (if (hasIt(context)) before.dropLast(1) else before).lastOrNull() in inVarnas
    }

    private val inVarnas: Set<dev.panini.shiksha.Varna> = Svara.entries.toSet<dev.panini.shiksha.Varna>() -
        setOf(Svara.A, Svara.AA) +
        setOf(Vyanjana.YA, Vyanjana.VA, Vyanjana.RA, Vyanjana.LA, Vyanjana.HA)

    override fun apply(context: DerivationState): DerivationChange {
        val ending = context.terms.last()
        return DerivationChange(
            context.replaceTermVarna(ending.id, 0, listOf(Vyanjana.DDHA), sutra),
            "8.3.78 substitutes ढ् for the ध् of षीध्वम् after the aṅga.",
        )
    }
}
