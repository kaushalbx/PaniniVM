package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 6.4.144 नस्तद्धिते: the ṭi of a भ stem in न् goes before a taddhita: राजक, आत्मीय, हास्तिक. The Kāśikā's vārttikas on सब्रह्मचारिन् and the rest are not given.
 *
 * Vārttika: `AshmanoVikareVartika`.
 */
object NastaddhiteTiSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.144", text = "नस्तद्धिते",
    hindiExplanation = "नकारान्त भसंज्ञक की टि का लोप होता है तद्धित परे।",
    type = SutraType.NITYA, chapter = 6, pada = 4, optional = false, kramaValue = 640144,
    role = SutraRole.Vidhi, action = SutraAction.LOPA, scope = SutraScope.DERIVATION,
), DerivationSutra {
    private fun target(state: DerivationState): TaddhitaJunction? = state.bhaJunction()?.takeIf {
        it.stem.varnas.lastOrNull() == Vyanjana.NA && it.stem.tiIndex() == it.stem.varnas.lastIndex - 1 && !state.forbidden(it, "6.4.144") &&
        // प्रकृत्याऽके राजन्यमनुष्ययुवानः (vārttika on 6.4.163): यौवनक.
        !(it.affix.upadesha == "वुञ्" && it.stem.surface in setOf("युवन्", "यौवन्")) }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val at = requireNotNull(target(context))
        return DerivationChange(context.deleteTermVarnas(at.stem.id, at.stem.tiIndex(), at.stem.varnas.size - at.stem.tiIndex(), sutra), "6.4.144 acts on ${at.stem.surface} before ${at.affix.surface}.")
    }
}
