package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.ashtadhyayi.taddhitaJunction
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/**
 * 7.4.27 रीङ् ऋतः: before a यादि affix that is neither kṛt nor sārvadhātuka, here यङ्, the final ऋ becomes री:
 * चेक्रीयते, जेह्रीयते. After a conjunct 7.4.30 gives guṇa instead.
 */
object RingRtahSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.27",
    text = "रीङ् ऋतः",
    hindiExplanation = "यङ् परे रहते ऋकारान्त अङ्ग के ऋ को रीङ् होता है, जैसे चेक्रीयते।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740027,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DHATU,
), DerivationSutra {
    private fun root(context: DerivationState) = context.rtBeforeYang()?.takeIf { !takesArtiGuna(it) } ?: beforeTaddhita(context) ?: beforeKya(context)

    /** पित्र्य: before a taddhita in य् as well (Kāśikā). */
    private fun beforeTaddhita(context: DerivationState) = context.taddhitaJunction()?.takeIf {
        it.stem.varnas.last() == Svara.R && it.affix.varnas.firstOrNull() == Vyanjana.YA }?.stem

    /** मात्रीयति, पित्रीयते: the noun before क्यच् and क्यङ्. */
    private fun beforeKya(context: DerivationState) = context.terms.zipWithNext().firstOrNull { (stem, affix) ->
        affix.upadesha in setOf("क्यच्", "क्यङ्") && affix.varnas.firstOrNull() == Vyanjana.YA && stem.varnas.lastOrNull() == Svara.R }?.first

    override fun matches(context: DerivationState) = root(context) != null
    override fun apply(context: DerivationState): DerivationChange {
        val root = requireNotNull(root(context))
        return DerivationChange(context.replaceTermVarna(root.id, root.varnas.lastIndex, listOf(Vyanjana.RA, Svara.II), sutra),
            "7.4.27 replaces the final ऋ with री.")
    }
}
