package dev.panini.ashtadhyayi.adhyaya6.pada3

import dev.panini.ashtadhyayi.*
import dev.panini.derivation.*
import dev.panini.shiksha.*
import dev.panini.sutra.*

/** 6.3.53 पद्यत्यतदर्थे: पद्याः शर्कराः; but पाद्यम्, water for the feet. */
object PadyatyAtadartheSutra : Sutra<DerivationState, DerivationChange>(
    number = "6.3.53", text = "पद्यत्यतदर्थे",
    hindiExplanation = "यत् परे पाद को पद् आदेश होता है, तदर्थ न हो तो।",
    type = SutraType.NITYA, chapter = 6, pada = 3, optional = false, kramaValue = 630053,
    role = SutraRole.Vidhi, action = SutraAction.ADESHA, scope = SutraScope.DERIVATION,
    priority = SutraPriority.APAVADA, blocks = setOf("6.4.148"),
), DerivationSutra {
    private fun target(state: DerivationState): TaddhitaJunction? = state.taddhitaJunction()?.takeIf { it.stem.surface == "पाद" && it.affix.upadesha == "यत्" &&
        state.context.requestedMeaning !in setOf(DerivationalMeaning.TADARTHA, DerivationalMeaning.TADARTHYA) }

    override fun matches(context: DerivationState) = target(context) != null

    override fun apply(context: DerivationState): DerivationChange {
        val at = requireNotNull(target(context))
        return DerivationChange(context.replaceTermVarnaRange(at.stem.id, 0, at.stem.varnas.size, "पद्".toVarnas(), emptyMap(), sutra), "6.3.53 acts on ${at.stem.surface} before ${at.affix.surface}.")
    }
}
