package dev.panini.ashtadhyayi.adhyaya7.pada4

import dev.panini.core.Lakara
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

/**
 * 7.4.52 ह एति: the स् of तास् and of अस् becomes ह् before ए: कर्ताहे, व्यतिहे (Kāśikā); so too in the passive periphrastic perfect,
 * कारयामाहे. With अस् as with तास् the ए is that of the first person.
 */
object HaEtiSutra : Sutra<DerivationState, DerivationChange>(
    number = "7.4.52",
    text = "ह एति",
    hindiExplanation = "लुट् में एकारादेश परे होने पर तास् के सकार के स्थान पर हकार होता है।",
    type = SutraType.NITYA,
    chapter = 7,
    pada = 4,
    optional = false,
    kramaValue = 740052,
    role = SutraRole.Vidhi,
    action = SutraAction.ADESHA,
    scope = SutraScope.DERIVATION,
), DerivationSutra {
    private fun site(context: DerivationState): Int {
        val rupa = context.effectiveContext.rupa
        return context.terms.indexOfFirst { it.varnas.lastOrNull() == Vyanjana.SA &&
            (rupa.lakara == Lakara.LUT && it.upadesha == "तासि" ||
                it.sourceDhatuId == "02.0060" && it.id != "abhyasa" && rupa.purusha == dev.panini.core.Purusha.UTTAMA) }
    }

    override fun matches(context: DerivationState): Boolean {
        val tasiIndex = site(context)
        return tasiIndex >= 0 && context.terms.getOrNull(tasiIndex + 1)?.varnas == listOf(Svara.E)
    }

    override fun apply(context: DerivationState): DerivationChange {
        val tasiIndex = site(context)
        val tasi = context.terms[tasiIndex]
        val ending = context.terms[tasiIndex + 1]
        return DerivationChange(
            context
                .deleteTermVarnas(tasi.id, tasi.varnas.lastIndex, 1, sutra)
                .replaceTermVarna(ending.id, 0, listOf(Vyanjana.HA, Svara.E), sutra),
            "7.4.52 replaces the final स् with ह before the e-ending.",
        )
    }
}
