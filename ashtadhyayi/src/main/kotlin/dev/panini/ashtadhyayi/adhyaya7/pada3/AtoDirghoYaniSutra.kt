package dev.panini.ashtadhyayi.adhyaya7.pada3

import dev.panini.derivation.isAshirling
import dev.panini.ashtadhyayi.adhyaya6.pada1.awaitsGaShap
import dev.panini.core.Lakara
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationStage
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.sutra.NimittaScope
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana

/**
 * 7.3.101: ato dīrgho yañi.
 * The final 'a' of an aṅga is lengthened when followed by a 'yañ'-initial suffix.
 * Primarily used in verbal derivation (e.g., bhavāmi).
 */
object AtoDirghoYaniSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.3.101",
    text = "अतो दीर्घो यञि",
    hindiExplanation = "यञादि प्रत्यय परे होने पर अदन्त अङ्ग को दीर्घ होता है।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 3,
    optional = false,
    kramaValue = 730101,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
    nimittaScope = NimittaScope.EXTERNAL,
    dependencies = setOf("6.4.1")
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        if (context.awaitsGaShap()) return false
        // The आ of the root and the अ of शप् are one आ by 6.1.101 first: श्रामि.
        if (context.terms.zipWithNext().any { (root, shap) -> root.kind == dev.panini.derivation.TermKind.DHATU && root.varnas.lastOrNull() == Svara.AA && shap.id == "shap" && shap.varnas == listOf(Svara.A) }) return false
        if (context.stage == DerivationStage.INITIAL || context.stage == DerivationStage.PRATYAYA_SELECTED) return false
        if ("6.4.1" !in context.activeAdhikaras) return false
        if (context.terms.size < 2) return false
        // A stem in आय first meets the यक् of the passive or the सीयुट् of the benedictive: गोपाय्यावहे, पनायिषीमहि.
        // So does a सन् or यङ् stem: एदिधिषिषीवहि.
        if (context.effectiveContext.isAshirling && context.terms.none { it.id == "siyut" || it.id == "yasut" }) return false
        // and in लुट्, लृट् and लृङ् it first meets तास् or स्य: बुभूषिष्यामि.
        if (context.effectiveContext.rupa.lakara in setOf(Lakara.LUT, Lakara.LRT, Lakara.LRNG) &&
            context.allEffectiveTerms.none { it.upadesha == "स्य" || it.upadesha == "तासि" }) return false
        if (context.effectiveContext.rupa.prayoga in setOf(dev.panini.core.Prayoga.KARMANI, dev.panini.core.Prayoga.BHAVE)) {
            if (context.effectiveContext.rupa.lakara in setOf(Lakara.LAT, Lakara.LOT, Lakara.LANG, Lakara.LING) &&
                context.allEffectiveTerms.none { it.upadesha == "यक्" }) return false
        }

        val stem = context.terms[context.terms.size - 2]
        val affix = context.terms.last()
        if (context.effectiveContext.rupa.lakara == Lakara.LOT && affix.upadesha == "झि") return false
        // In लुङ् the च्लि comes between the stem and the ending: अगोपायिष्व.
        if (context.effectiveContext.rupa.lakara == Lakara.LUNG && "3.1.43" !in context.appliedSutras) return false
        if (context.effectiveContext.rupa.lakara in setOf(Lakara.LANG, Lakara.LRNG, Lakara.LUNG, Lakara.LING) &&
            affix.upadesha == "मिप्" && "3.4.101" !in context.appliedSutras
        ) return false
        if (affix.sourceTingAffix == null) return false
        if (affix.upadesha == "ङि") return false

        val isAEnding = stem.varnas.lastOrNull() == Svara.A
        val startsWithYan = affix.varnas.firstOrNull() in setOf(
            Vyanjana.YA, Vyanjana.VA, Vyanjana.RA, Vyanjana.LA, Vyanjana.NYA,
            Vyanjana.MA, Vyanjana.NGA, Vyanjana.NNA, Vyanjana.NA,
        )

        return isAEnding && startsWithYan
    }

    override fun apply(context: DerivationState): DerivationChange {
        val stem = context.terms[context.terms.size - 2]

        return DerivationChange(
            state = context.replaceTermVarna(stem.id, stem.varnas.lastIndex, listOf(Svara.AA), sutra)
                .copy(stage = DerivationStage.ANGAKARYA),
            explanation = "7.3.101: Lengthened final 'a' before yañ-initial suffix."
        )
    }
}
