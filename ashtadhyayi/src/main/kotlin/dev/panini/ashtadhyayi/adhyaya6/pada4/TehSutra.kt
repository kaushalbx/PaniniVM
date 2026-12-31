package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.adhyaya5.pada2.PuranaNumeralClasses
import dev.panini.core.ItMarker
import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.derivation.TermKind
import dev.panini.derivation.WholeAffixDesignationPolicy
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/**
 * 6.4.143: teḥ.
 * Deletion of the final 'ṭi' (vowel onwards) of the stem before a ḍ-it (ḍit) suffix.
 * Here, we delete 'ās' from 'tās' to yield 't' before the 'ḍā' suffix (which is marked as ḍit).
 */
object TehSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.143",
    text = "टेः",
    hindiExplanation = "डित् प्रत्यय परे होने पर अङ्ग के टि-भाग का लोप होता है।",
    type = SutraType.NITYA,
    chapter = 6,
    pada = 4,
    optional = false,
    kramaValue = 640143,
    role = SutraRole.Vidhi,
    action = SutraAction.LOPA,
    scope = SutraScope.DERIVATION,
    stage = dev.panini.sutra.SutraStage.ANGAKARYA,
    blocks = setOf("7.4.50"),
), DerivationSutra {
    override fun matches(context: DerivationState): Boolean {
        if (beforeDa(context) != null) return true
        val ending = context.terms.lastOrNull() ?: return false
        val stem = context.terms.getOrNull(context.terms.lastIndex - 1) ?: return false

        // The initial ड् was designated by 1.3.7; after its lopa, the marker
        // retained in sthānī provenance continues to license this rule.
        val isDit = ending.kind == TermKind.PRATYAYA &&
            ending.hasEffectiveMarker(ItMarker.T) &&
            (ending.matchesUpadesha("डा") || ending.matchesUpadesha("डट्") || ending.matchesUpadesha("डाच्"))

        // डाच् is added with the imitation said twice (डाचि विवक्षिते द्वे) and 6.1.100 applied; ṭi-lopa waits for them.
        if (ending.matchesUpadesha("डाच्") && "6.1.100" !in context.appliedSutras) return false

        return isDit && (
            (stem.id == "tasi" && stem.varnas in setOf(
                listOf(Vyanjana.TA, Svara.AA, Vyanjana.SA, Svara.I),
                listOf(Vyanjana.TA, Svara.AA, Vyanjana.SA),
            )) ||
                (stem.id != "tasi" && stem.varnas.lastOrNull() == Vyanjana.TA) ||
                (stem.varnas.lastOrNull() == Svara.I && stem.compoundHeadUpadesha in
                    PuranaNumeralClasses.shashtyadiHeads)
            )
    }

    /** The ड of 3.2.48–50 and 3.2.97–101 has its ड् for this alone (डित्यभस्याप्यनुबन्धकरणसामर्थ्यात्): अन्तग, तिमिह, उपसरज. */
    private fun beforeDa(context: DerivationState): dev.panini.derivation.DerivationTerm? {
        // Before a taddhita as well: त्रिंश (5.2.46), कुतुप (5.3.89), कतर, कतम (5.3.92, 5.3.93). विंशति has 6.4.142.
        context.terms.lastOrNull()?.takeIf { (it.id == "taddhita" || it.upadesha == "डाप्") && it.upadesha in setOf("डाप्", "डुलच्", "डामहच्", "डिमच्", "डिनिँ", "ड्वुन्", "डतिँ", "डति", "डण्", "ड्यण्", "ड्यत्", "ड्य", "ड", "डुपच्", "डतरच्", "डतमच्", "ड्मतुँप्", "ड्मतुप्", "ड्वलच्") && !it.itProcessingPending }?.let { affix ->
            context.terms.getOrNull(context.terms.indexOf(affix) - 1)?.takeIf { it.kind == TermKind.PRATIPADIKA && sutra !in context.appliedSutras && "6.4.142" !in context.appliedSutras && "6.4.144" !in context.appliedSutras &&
                !TiVimshaterDitiSutra.matches(context) }?.let { return it }
        }
        val affix = context.terms.lastOrNull()?.takeIf { it.id == "krt" && it.upadesha in setOf("ड", "डु") && !it.itProcessingPending } ?: return null
        return context.terms.getOrNull(context.terms.indexOf(affix) - 1)?.takeIf { it.kind == TermKind.DHATU && sutra !in context.appliedSutras }
    }

    override fun apply(context: DerivationState): DerivationChange {
        beforeDa(context)?.let { root ->
            val from = root.varnas.indexOfLast { it is Svara }
            return DerivationChange(context.deleteTermVarnas(root.id, from, root.varnas.size - from, sutra), "6.4.143 drops the ṭi of ${root.surface} before a डित् affix.")
        }
        val stemIndex = context.terms.lastIndex - 1
        val stem = context.terms[stemIndex]

        // Delete the ṭi portion ('āsi'/'ās') from tāsi, yielding 't' ('त्').
        // In this engine 6.4.143 runs before 1.3.9 consumes the ḍ-it marker,
        // so the tāsi term can still have its upadeśa surface here.
        val source = stem.varnas.last()
        val replacement = if (source == Svara.I) listOf(Svara.A) else emptyList()
        // Before डाच् the ṭi (1.1.64 अचोऽन्त्यादि टि) is the whole अत्: पटपटत् → पटपट्.
        val dac = context.terms.last().matchesUpadesha("डाच्")
        val result = if (stem.id == "tasi") listOf(Vyanjana.TA)
            else if (dac) stem.varnas.subList(0, stem.varnas.indexOfLast { it is Svara })
            else stem.varnas.dropLast(1) + replacement

        val state = if (stem.kind in setOf(TermKind.PRATYAYA, TermKind.AGAMA, TermKind.AUGMENT)) {
            context.replaceWholeAffix(
                id = stem.id,
                varnas = result,
                sutra = sutra,
                policy = WholeAffixDesignationPolicy.Consume,
                upadesha = stem.upadesha,
            )
        } else {
            context.substituteTermVarnas(stem.id, result, source, replacement, sutra)
        }

        return DerivationChange(
            state = state,
            explanation = "6.4.143 performs lopa of the ṭi portion of ${stem.surface} before a ḍit suffix."
        )
    }
}
