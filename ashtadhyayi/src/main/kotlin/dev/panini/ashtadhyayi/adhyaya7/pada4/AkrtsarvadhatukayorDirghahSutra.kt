package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.derivation.DerivationChange
import dev.panini.derivation.DerivationState
import dev.panini.derivation.DerivationSutra
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.sutra.Sutra
import dev.panini.sutra.SutraAction
import dev.panini.sutra.SutraRole
import dev.panini.sutra.SutraScope
import dev.panini.sutra.SutraType

/** 7.4.25 अकृत्सार्वधातुकयोर्दीर्घः: a final इ or उ is lengthened before it: चीयात्, जीयात्, स्तूयात्. */
object AkrtsarvadhatukayorDirghahSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.25",
    text = "अकृत्सार्वधातुकयोर्दीर्घः",
    hindiExplanation = "कृत् और सार्वधातुक से भिन्न यकारादि कित्-ङित् प्रत्यय परे अजन्त अङ्ग को दीर्घ होता है।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740025,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private val long: Map<Varna, Varna> = mapOf(Svara.I to Svara.II, Svara.U to Svara.UU)
    // The रि of 7.4.28 (रिङ्, not 7.4.27 रीङ्) stays short: क्रियात्.
    /** A nominal stem before क्यङ्, also a यादि ṅit affix that is neither kṛt nor sārvadhātuka: श्येनायते (Kāśikā on 3.1.11). */
    private fun stemBeforeKyang(context: DerivationState): dev.panini.derivation.DerivationTerm? {
        val index = context.terms.indexOfFirst { it.kind == dev.panini.derivation.TermKind.PRATIPADIKA }
        val next = context.terms.getOrNull(index + 1) ?: return null
        return context.terms.getOrNull(index)?.takeIf { next.upadesha in setOf("क्यङ्", "क्यष्") && !next.itProcessingPending && next.varnas.firstOrNull() == dev.panini.shiksha.Vyanjana.YA }
    }

    /** Before क्यच् an अ is ई by 7.4.33; इ and उ are long here (कवीयति), but not in the Veda (7.4.35). */
    private fun stemBeforeKyac(context: DerivationState) = context.terms.zipWithNext().firstOrNull { (stem, affix) ->
        affix.upadesha == "क्यच्" && affix.varnas.firstOrNull() == dev.panini.shiksha.Vyanjana.YA && stem.varnas.lastOrNull() in long && !NaChandasyaputrasyaSutra.governs(context, stem)
    }?.first

    private fun root(context: DerivationState) = (rootBeforeKitYasut(context)?.takeUnless { EterLingiSutra.governs(context) } ?: rootBeforeYang(context))?.takeIf {
        it.varnas.lastOrNull() in long && RingShayaglingkshuSutra.sutra !in context.appliedSutras
    } ?: stemBeforeKyac(context) ?: stemBeforeKyang(context)?.takeIf { it.varnas.lastOrNull() in long || it.varnas.lastOrNull() == Svara.A }

    /** यङ् is a यादि ṅit affix, neither kṛt nor sārvadhātuka: कोकूयते, चेचीयते. */
    private fun rootBeforeYang(context: DerivationState): dev.panini.derivation.DerivationTerm? {
        val index = context.terms.indexOfFirst { it.kind == dev.panini.derivation.TermKind.DHATU && it.id != "abhyasa" }
        val next = context.terms.drop(index + 1).firstOrNull { it.varnas.isNotEmpty() } ?: return null
        return context.terms.getOrNull(index)?.takeIf { next.upadesha == "यङ्" && next.varnas.firstOrNull() == dev.panini.shiksha.Vyanjana.YA }
    }
    override fun matches(context: DerivationState) = root(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(long[root.varnas.last()] ?: Svara.AA), sutra),
            "7.4.25 lengthens the final vowel of the aṅga before a यादि kit or ṅit affix.")
    }
}
