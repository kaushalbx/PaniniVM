package dev.panini.ashtadhyayi.adhyaya7.pada1

import dev.panini.ashtadhyayi.adhyaya6.pada4.followingAffix
import dev.panini.ashtadhyayi.adhyaya6.pada4.isKngit
import dev.panini.core.Lakara
import dev.panini.derivation.*
import dev.panini.shiksha.Svara
import dev.panini.shiksha.Varna
import dev.panini.shiksha.Vyanjana
import dev.panini.sutra.*

/**
 * The ॠ-final root before a kit or ṅit affix; elsewhere guṇa and vṛddhi prevail (Kāśikā on 7.1.102: आस्तरणम्).
 * लिट् has guṇa by 7.4.11, and before श्ना the short vowel of 7.3.80 is taught instead (शृणाति).
 */
private fun DerivationState.rrFinalRoot(): DerivationTerm? {
    val root = terms.firstOrNull { it.kind == TermKind.DHATU && it.id != "abhyasa" } ?: return null
    if (root.varnas.lastOrNull() != Svara.RR || effectiveContext.rupa.lakara == Lakara.LIT) return null
    val affix = followingAffix(root)?.affix ?: return null
    return root.takeIf { !affix.matchesUpadesha("श्ना") && isKngit(affix) }
}

private val oshthya = setOf<Varna>(Vyanjana.PA, Vyanjana.PHA, Vyanjana.BA, Vyanjana.BHA, Vyanjana.MA, Vyanjana.VA)

/** 7.1.100 ॠत इद्धातोः: इ (with र् by 1.1.51) for a root's final ॠ: किरति, शीर्ण, तीर्त्वा. */
object RtaIddhatohSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.100", text = "ॠत इद्धातोः",
    hindiExplanation = "ॠकारान्त धातु-अङ्ग के ॠ को इ (इर्) होता है।",
    type = SutraType.NITYA, chapter = 7, pada = 1, optional = false, kramaValue = 710100,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU, stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    private fun root(context: DerivationState) = context.rrFinalRoot()?.takeIf { it.varnas.getOrNull(it.varnas.lastIndex - 1) !in oshthya }
    override fun matches(context: DerivationState) = root(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Svara.I, Vyanjana.RA), sutra),
            "7.1.100 replaces the root's final ॠ with इर्.")
    }
}

/** 7.1.102 उदोष्ठ्यपूर्वस्य: उर् when a labial of the aṅga precedes the ॠ: पूर्त. */
object UdOshthyapurvasyaSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.1.102", text = "उदोष्ठ्यपूर्वस्य",
    hindiExplanation = "ओष्ठ्य वर्ण पूर्व हो तो ॠकारान्त धातु के ॠ को उ (उर्) होता है।",
    type = SutraType.NITYA, chapter = 7, pada = 1, optional = false, kramaValue = 710102,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DHATU, stage = SutraStage.ANGAKARYA,
), DerivationSutra {
    private fun root(context: DerivationState) = context.rrFinalRoot()?.takeIf { it.varnas.getOrNull(it.varnas.lastIndex - 1) in oshthya }
    override fun matches(context: DerivationState) = root(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Svara.U, Vyanjana.RA), sutra),
            "7.1.102 replaces the root's final ॠ with उर् after a labial.")
    }
}
