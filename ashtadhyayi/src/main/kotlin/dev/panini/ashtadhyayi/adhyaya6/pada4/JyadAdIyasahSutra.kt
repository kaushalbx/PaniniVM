package dev.panini.ashtadhyayi.adhyaya6.pada4

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.4.160 ज्यादादीयसः: ज्यायस्. */
object JyadAdIyasahSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.4.160", text = "ज्यादादीयसः",
    hindiExplanation = "ज्य के बाद ईयस् के ई को आ होता है।",
    type = SutraType.NITYA, chapter = 6, pada = 4, optional = false, kramaValue = 640160,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION, blocks = setOf("6.1.87", "6.1.101"),
), DerivationSutra {
    private fun target(state: DerivationState) = state.taddhitaJunction()?.takeIf { it.affix.upadesha == "ईयसुँन्" && it.stem.surface == "ज्य" && it.affix.varnas.firstOrNull() == Svara.II }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val at = requireNotNull(target(context))
        return DerivationChange(context.replaceTermVarna(at.affix.id, 0, listOf(Svara.AA), sutra), "6.4.160 puts आ for the ई of ईयस् after ज्य.")
    }
}
